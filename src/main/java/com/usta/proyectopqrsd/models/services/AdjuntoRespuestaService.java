package com.usta.proyectopqrsd.models.services;

import java.util.List;

import com.usta.proyectopqrsd.entities.AdjuntoRespuestaEntity;

/**
 * AdjuntoRespuestaService
 *
 * This interface defines the service layer contract for managing {@link AdjuntoRespuestaEntity}.
 * It abstracts the business logic for handling file attachments associated with responses
 * (e.g., documents or evidence uploaded as part of a PQRSD response).
 *
 * Purpose:
 * - Encapsulates operations for creating, reading, updating, and deleting response attachments.
 * - Provides a clear separation between the persistence layer (DAO/Repository) and higher layers
 *   like controllers or APIs.
 *
 * Notes:
 * - This is an interface only; the actual implementation should be provided
 *   in a corresponding service implementation class (e.g., AdjuntoRespuestaServiceImpl).
 * - Exceptions and validation logic should be handled in the implementation layer.
 */
public interface AdjuntoRespuestaService {

    /**
     * Retrieve all attachments from the system.
     *
     * @return a list of all {@link AdjuntoRespuestaEntity} objects stored.
     *         Never null, but can be empty if no records exist.
     */
    List<AdjuntoRespuestaEntity> findAll();

    /**
     * Retrieve a single attachment by its unique identifier.
     *
     * @param id the unique identifier (primary key) of the attachment.
     * @return the {@link AdjuntoRespuestaEntity} matching the given id,
     *         or null if no entity exists with that id.
     */
    AdjuntoRespuestaEntity findById(Long id);

    /**
     * Persist a new attachment or update an existing one.
     *
     * @param adjuntoRespuesta the attachment entity to be saved.
     *                         Must not be null and should have valid attributes.
     */
    void save(AdjuntoRespuestaEntity adjuntoRespuesta);

    /**
     * Delete an attachment by its unique identifier.
     *
     * @param id the unique identifier (primary key) of the attachment.
     *           If no entity exists with the given id, the operation is ignored.
     */
    void deleteById(Long id);

    /**
     * Update an existing attachment.
     *
     * @param adjuntoRespuesta the attachment entity with updated data.
     * @return the updated {@link AdjuntoRespuestaEntity} instance after persistence.
     *
     * Notes:
     * - Typically requires that the entity already exists in the database.
     * - Implementations may throw exceptions if the entity does not exist.
     */
    AdjuntoRespuestaEntity update(AdjuntoRespuestaEntity adjuntoRespuesta);
}

/*
 * ===== Technical Summary =====
 * The AdjuntoRespuestaService interface defines the contract for managing response attachments.
 * It provides standard CRUD-like methods to interact with the entity AdjuntoRespuestaEntity.
 *
 * Key Features:
 * - Retrieve all attachments or a specific one by ID.
 * - Save new attachments and update existing ones.
 * - Delete attachments by ID.
 *
 * Assumptions & Limitations:
 * - Assumes that IDs are unique and of type Long.
 * - The interface itself does not enforce validation or error handling.
 * - Actual database interaction is delegated to an implementation class that uses DAOs.
 *
 * Use Case:
 * - Used by controllers or APIs to handle user requests related to attachments
 *   (e.g., uploading files, retrieving them for display, or deleting them).
 */

