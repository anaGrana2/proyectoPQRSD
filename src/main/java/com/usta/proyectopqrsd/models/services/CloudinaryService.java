package com.usta.proyectopqrsd.models.services;

import java.io.IOException;
import java.util.Map;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.cloudinary.Cloudinary;
import com.cloudinary.Transformation;
import com.cloudinary.utils.ObjectUtils;

@Service
public class CloudinaryService {

    private final Cloudinary cloudinary;

    public CloudinaryService(Cloudinary cloudinary) {
        this.cloudinary = cloudinary;
    }

    /**
     * Subir archivo a Cloudinary.
     * resourceType -> "image" o "raw"
     * publicId -> nombre limpio (sin folder ni extensión)
     */
    public Map<String, Object> upload(MultipartFile file, String folder, String publicId, String resourceType) throws IOException {
        var options = ObjectUtils.asMap(
                "folder", folder,
                "public_id", publicId,
                "resource_type", resourceType,
                "type", "upload",
                "overwrite", true
        );
        return cloudinary.uploader().upload(file.getBytes(), options);
    }

    /**
     * URL pública para ver/preview (no firmada).
     * Si publicId ya incluye la carpeta (ej: "pqrsd/33/mensajes/miFile"), funciona.
     */
    public String buildFileUrl(String publicId, String resourceType, String format) {
        String id = publicId;
        // si cloudinary espera la extensión por separado, no la forcemos si ya está incluida.
        return cloudinary.url()
                .resourceType(resourceType)
                .type("upload")
                .secure(true)
                .format(format)
                .signed(false)
                .generate(id);
    }

    public String buildFileUrl(String publicId, String resourceType) {
        return buildFileUrl(publicId, resourceType, null);
    }

    /**
     * URL que fuerza descarga (attachment) para raw assets.
     * Usa transformation flags("attachment") y signed(false).
     */
    public String buildAttachmentUrl(String publicId, String format) {
        return cloudinary.url()
                .resourceType("raw")
                .type("upload")
                .secure(true)
                .transformation(new Transformation().flags("attachment"))
                .format(format)
                .signed(false)
                .generate(publicId);
    }

    public String buildAttachmentUrl(String publicId) {
        return buildAttachmentUrl(publicId, null);
    }

    public Map<String, Object> delete(String publicId) throws IOException {
        return cloudinary.uploader().destroy(publicId, ObjectUtils.asMap("resource_type", "auto"));
    }
}