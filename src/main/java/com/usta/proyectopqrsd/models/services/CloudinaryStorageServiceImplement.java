package com.usta.proyectopqrsd.models.services;

import java.io.IOException;
import java.text.Normalizer;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.cloudinary.Cloudinary;
import com.cloudinary.utils.ObjectUtils;

/**
 * CloudinaryStorageServiceImplement
 *
 * Purpose:
 * - Service implementation for storing and deleting files using Cloudinary as the backing storage.
 * - Provides two upload methods:
 *   1) storeFile: uploads the file and returns a signed delivery URL (String).
 *   2) uploadFile: uploads the file and returns the raw Cloudinary response (Map) for further processing.
 *
 * Design notes:
 * - Decides Cloudinary resource_type and upload parameters based on file content type (PDF vs image).
 * - Generates stable and readable public IDs for PDFs and uses Cloudinary's unique filename handling for images.
 * - Builds signed URLs (with version) to avoid authorization issues when strict delivery security is enabled.
 *
 * Operational considerations:
 * - Autowired Cloudinary client must be properly configured (cloud_name, api_key, api_secret).
 * - This service loads file bytes into memory (file.getBytes()); for large files, consider streaming uploads.
 * - System.out/System.err are used for logging; prefer a logging framework (e.g., SLF4J) in production.
 *
 * Limitations/Assumptions:
 * - PDF detection relies on content type and/or extension; no deep inspection is performed.
 * - Raw type Maps are used in responses; consider replacing with typed DTOs or parameterized Map<String, Object>.
 * - Returning null from storeFile when input is empty may require null-handling by callers.
 */
@Service
public class CloudinaryStorageServiceImplement implements FileStorageService {

    // Cloudinary client configured via Spring context (must include credentials and cloud name).
    @Autowired
    private Cloudinary cloudinary;

    /**
     * Uploads a file to Cloudinary and returns a signed delivery URL.
     *
     * Behavior:
     * - If the file is a PDF (by content type or extension), it is uploaded as resource_type="raw"
     *   with a deterministic public_id that includes ".pdf" and a short UUID suffix.
     * - Otherwise, it is treated as an image and uploaded with resource_type="image" to a folder
     *   using Cloudinary's unique filename handling.
     * - After upload, constructs a signed, versioned HTTPS URL to avoid 401 errors when signature is required.
     *
     * Parameters:
     * - file: MultipartFile to upload. Null or empty files return null (no-op).
     *
     * Returns:
     * - String: a signed Cloudinary URL pointing to the uploaded asset, or null if input was empty.
     *
     * Throws:
     * - IOException: if Cloudinary upload fails or I/O issues occur.
     *
     * Notes:
     * - version: used as cache-busting in the generated URL if present.
     * - publicId: for PDFs it includes the ".pdf" extension; for images it is managed by Cloudinary.
     * - Consider aligning the chosen "delivery type" with security policy (upload/authenticated/private).
     */
    @Override
    public String storeFile(MultipartFile file) throws IOException {
        if (file == null || file.isEmpty()) return null;

        final String originalName = file.getOriginalFilename() != null ? file.getOriginalFilename() : "archivo";
        final String contentType  = file.getContentType() != null ? file.getContentType() : "";
        final String baseName     = getBaseName(originalName);
        final String ext          = getExtension(originalName).toLowerCase();
        final boolean isPdf       = "application/pdf".equalsIgnoreCase(contentType) || "pdf".equals(ext);

        try {
            Map<String, Object> options = new HashMap<>();
            Map res;

            if (isPdf) {
                // PDF: always resource_type=raw, public delivery (type=upload) and extension included in public_id
                String publicId = "pqrsd/adjuntos/" + slugify(baseName) + "-" + shortUuid() + ".pdf";
                options.put("resource_type", "raw");
                options.put("type", "upload");
                options.put("public_id", publicId);     // includes .pdf
                options.put("overwrite", false);

                res = cloudinary.uploader().upload(file.getBytes(), options);
            } else {
                // Images: resource_type=image, public delivery, grouped by folder
                options.put("resource_type", "image");
                options.put("type", "upload");
                options.put("folder", "pqrsd/adjuntos");
                options.put("use_filename", true);
                options.put("unique_filename", true);
                options.put("overwrite", false);

                res = cloudinary.uploader().upload(file.getBytes(), options);
            }

            // Cloudinary response data (raw Map; values may be null depending on resource type)
            String secureUrl    = str(res.get("secure_url"));
            String publicId     = str(res.get("public_id"));
            String resourceType = str(res.get("resource_type")); // raw | image
            String deliveryType = str(res.get("type"));          // upload | authenticated | private
            String format       = str(res.get("format"));        // pdf, jpg, png (may be empty for raw)
            Long   version      = num(res.get("version"));       // v123...
            Long   bytes        = num(res.get("bytes"));
            String assetId      = str(res.get("asset_id"));

            System.out.println("Cloudinary upload -> rtype=" + resourceType
                    + " type=" + deliveryType
                    + " public_id=" + publicId
                    + " v=" + version
                    + " url=" + secureUrl);

            // Build a signed delivery URL (helps avoid 401s in stricter security setups)
            // Notes:
            // - For raw PDFs with ".pdf" in public_id, generate as-is.
            // - For images, signed URLs also work even if not strictly required.
            String toGenerateId = publicId; // includes .pdf when resource_type is raw
            String signedUrl = cloudinary.url()
                    .secure(true)
                    .resourceType(resourceType)  // "raw" or "image"
                    .type("upload")
                    .version(version)            // preserves cache-busting
                    .signed(true)                // request a signed URL
                    .generate(toGenerateId);

            // If you persist metadata, do it at the service layer that orchestrates entities:
            // secureUrl, publicId, resourceType, deliveryType, version, bytes, assetId, format

            // Return signed URL to ensure accessibility even under strict security policies
            return signedUrl;

        } catch (IOException e) {
            System.err.println("Error al subir el archivo a Cloudinary: " + e.getMessage());
            throw new IOException("Error al subir el archivo a Cloudinary.", e);
        }
    }

    // Helpers

    /**
     * Extracts the base filename without path and extension.
     *
     * Parameters:
     * - filename: original filename possibly including path separators.
     *
     * Returns:
     * - String base name (no extension).
     */
    private static String getBaseName(String filename) {
        int slash = Math.max(filename.lastIndexOf('/'), filename.lastIndexOf('\\'));
        String name = (slash >= 0) ? filename.substring(slash + 1) : filename;
        int dot = name.lastIndexOf('.');
        return (dot >= 0) ? name.substring(0, dot) : name;
    }

    /**
     * Extracts the extension (without dot) from a filename.
     *
     * Parameters:
     * - filename: filename to inspect.
     *
     * Returns:
     * - String extension or empty string if none.
     */
    private static String getExtension(String filename) {
        int dot = filename.lastIndexOf('.');
        return (dot >= 0) ? filename.substring(dot + 1) : "";
    }

    /**
     * Produces a URL-safe "slug" from a string.
     * - Removes diacritics, lowercases, and replaces invalid characters with hyphens.
     *
     * Parameters:
     * - input: source string to slugify.
     *
     * Returns:
     * - Slugified string suitable for use in public_id components.
     */
    private static String slugify(String input) {
        String norm = Normalizer.normalize(input, Normalizer.Form.NFD)
                .replaceAll("\\p{InCombiningDiacriticalMarks}+", "");
        return norm.toLowerCase()
                .replaceAll("[^a-z0-9._-]", "-")
                .replaceAll("-{2,}", "-")
                .replaceAll("^-|-$", "");
    }

    /**
     * Generates a short, random identifier for disambiguation.
     *
     * Returns:
     * - 7-character hex-like string (derived from UUID).
     */
    private static String shortUuid() {
        return UUID.randomUUID().toString().replace("-", "").substring(0, 7);
    }

    /**
     * Safely casts an object to String, returning null if the object is null.
     */
    private static String str(Object o) { return o == null ? null : String.valueOf(o); }

    /**
     * Attempts to convert an object to a Long.
     * - Accepts Number instances or numeric strings.
     *
     * Returns:
     * - Long value or null if parsing fails or input is null.
     */
    private static Long num(Object o) {
        if (o == null) return null;
        if (o instanceof Number n) return n.longValue();
        try { return Long.parseLong(String.valueOf(o)); } catch (Exception e) { return null; }
    }


    // ✅ Subir archivo PDF, JPG, etc.

    /**
     * Uploads a file to Cloudinary and returns the raw response map.
     *
     * Behavior:
     * - Defaults to resource_type="auto" with a random public_id.
     * - If content type is exactly "application/pdf", switches to resource_type="raw",
     *   sets format="pdf", and access_mode="public".
     *
     * Parameters:
     * - file: MultipartFile to upload.
     *
     * Returns:
     * - Map: Cloudinary upload result (raw, untyped). Keys commonly include:
     *   public_id, secure_url, version, resource_type, bytes, format, asset_id, etc.
     *
     * Throws:
     * - IOException: if the upload fails.
     *
     * Notes:
     * - This method coexists with storeFile; choose the one that fits your contract
     *   (URL-only vs full metadata). Avoid duplicating logic in callers.
     * - publicId is a random UUID here; foldering/naming conventions differ from storeFile.
     */
    public Map uploadFile(MultipartFile file) throws IOException {
        String contentType = file.getContentType();
        String resourceType = "auto";
        String publicId = UUID.randomUUID().toString(); // unique name

        Map params = new HashMap();
        params.put("resource_type", resourceType);
        params.put("public_id", publicId);

        if (contentType != null && contentType.equals("application/pdf")) {
            resourceType = "raw";
            params.put("resource_type", resourceType);
            params.put("format", "pdf");
            params.put("access_mode", "public"); // 👈 explicit access mode
        }

        return cloudinary.uploader().upload(file.getBytes(), params);
    }




    // ✅ Eliminar archivo por public_id

    /**
     * Deletes a Cloudinary asset by its public_id.
     *
     * Parameters:
     * - publicId: the Cloudinary public identifier of the asset to delete.
     *
     * Returns:
     * - Map: Cloudinary deletion result (e.g., {result=ok} or error details).
     *
     * Throws:
     * - IOException: if the deletion request fails.
     *
     * Notes:
     * - For non-image resources (e.g., raw), Cloudinary infers resource_type; specify options if needed for edge cases.
     */
    public Map deleteFile(String publicId) throws IOException {
        return cloudinary.uploader().destroy(publicId, ObjectUtils.emptyMap());
    }
}

/*
Summary (Technical Note):
This service integrates with Cloudinary to upload and delete files. It offers:
- storeFile(MultipartFile): uploads PDFs as raw and images as image resources, then returns a signed, versioned URL.
- uploadFile(MultipartFile): performs an upload with basic heuristics (raw for PDFs) and returns the raw response Map.
It also includes helper utilities for filename parsing and slug generation. The implementation uses in-memory byte
uploads and prints to stdout/stderr; for production, consider streaming uploads and a proper logging framework.
Security-wise, signed URLs help avoid 401s under stricter delivery policies. Mind that Maps are raw and that null may
be returned for empty input in storeFile; callers should handle these cases appropriately.
*/