package com.usta.proyectopqrsd.models.services;

import java.io.IOException;
import java.util.Map;

import org.springframework.web.multipart.MultipartFile;

/**
 * Service interface for handling file storage operations.
 * 
 * This interface defines methods for storing, uploading, and deleting files,
 * typically used for handling file attachments or documents in the system.
 * 
 * Notes:
 * - All methods may throw {@link IOException} in case of I/O or storage errors.
 * - Implementations may interact with local filesystem, cloud storage, or external services.
 * - Methods return either a file reference (String) or metadata in a Map.
 */
public interface FileStorageService {

    /**
     * Store a file in the storage system.
     *
     * @param file the {@link MultipartFile} to be stored; must not be null.
     * @return a String representing the stored file path or identifier.
     * @throws IOException if an error occurs during file storage.
     */
    String storeFile(MultipartFile file) throws IOException;

    /**
     * Upload a file and return metadata about the stored file.
     *
     * @param file the {@link MultipartFile} to be uploaded; must not be null.
     * @return a {@link Map} containing metadata about the uploaded file, such as
     *         file ID, URL, size, or other relevant information.
     * @throws IOException if an error occurs during file upload.
     */
    Map<Object, Object> uploadFile(MultipartFile file) throws IOException;

    /**
     * Delete a file from the storage system.
     *
     * @param publicId a String representing the file's unique identifier in storage.
     * @return a {@link Map} containing the result of the deletion, e.g., success status.
     * @throws IOException if an error occurs during file deletion.
     */
    Map deleteFile(String publicId) throws IOException;
}
