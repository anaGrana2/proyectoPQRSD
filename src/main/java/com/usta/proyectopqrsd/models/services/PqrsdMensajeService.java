package com.usta.proyectopqrsd.models.services;

import java.util.List;

import org.springframework.web.multipart.MultipartFile;

import com.usta.proyectopqrsd.entities.PqrsdMensajeEntity;

/**
 * Service interface for managing PqrsdMensajeEntity objects.
 * 
 * This interface defines the business operations for messages associated
 * with PQRSD requests, including CRUD operations, as well as creating
 * text and file-based messages.
 */
public interface PqrsdMensajeService {

    /**
     * Retrieve all messages from the database.
     *
     * @return List of all PqrsdMensajeEntity objects
     */
    List<PqrsdMensajeEntity> findAll();

    /**
     * Retrieve a specific message by its unique ID.
     *
     * @param id Unique identifier of the message
     * @return PqrsdMensajeEntity if found, otherwise null
     */
    PqrsdMensajeEntity findById(Long id);

    /**
     * Save a new message in the database.
     *
     * @param mensaje The PqrsdMensajeEntity object to save
     */
    void save(PqrsdMensajeEntity mensaje);

    /**
     * Delete a message from the database by its ID.
     *
     * @param id Unique identifier of the message to delete
     */
    void deleteById(Long id);

    /**
     * Update an existing message.
     *
     * @param mensaje The updated PqrsdMensajeEntity object
     * @return The updated PqrsdMensajeEntity after saving
     */
    PqrsdMensajeEntity update(PqrsdMensajeEntity mensaje);

    // ----------------- Additional Business Methods -----------------

    /**
     * Retrieve all messages associated with a specific PQRSD request.
     *
     * @param idPqrsd Unique identifier of the PQRSD request
     * @return List of PqrsdMensajeEntity objects linked to the request
     */
    List<PqrsdMensajeEntity> obtenerMensajesPorPqrsd(Long idPqrsd);

    /**
     * Create a text message associated with a PQRSD request.
     *
     * @param idPqrsd Unique identifier of the PQRSD request
     * @param idFuncionario Unique identifier of the employee sending the message
     * @param contenido The text content of the message
     * @return The newly created PqrsdMensajeEntity object
     */
    PqrsdMensajeEntity crearMensajeTexto(Long idPqrsd, Long idFuncionario, String contenido);

    /**
     * Create a file attachment message associated with a PQRSD request.
     *
     * @param idPqrsd Unique identifier of the PQRSD request
     * @param idFuncionario Unique identifier of the employee sending the message
     * @param file The file to attach to the message
     * @param nombreArchivo The original name of the file
     * @return The newly created PqrsdMensajeEntity object representing the attachment
     * @throws Exception If the file upload or storage fails
     */
    PqrsdMensajeEntity crearMensajeAdjunto(Long idPqrsd, Long idFuncionario, MultipartFile file, String nombreArchivo) throws Exception;
}
