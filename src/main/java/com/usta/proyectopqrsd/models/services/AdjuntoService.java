package com.usta.proyectopqrsd.models.services;

import java.util.List;

import com.usta.proyectopqrsd.entities.AdjuntoEntity;

/**
 * AdjuntoService
 *
 * This interface defines the contract for managing {@link AdjuntoEntity} objects,
 * which represent attachments in the system.
 *
 * Purpose:
 * - Provides an abstraction for CRUD operations related to attachments.
 * - Ensures a clear separation between business logic and persistence layer.
 *
 * Notes:
 * - This is only the interface; the actual implementation must be provided
 *   (e.g., by a class annotated with @Service).
 * - Method signatures follow typical service layer conventions in Spring applications.
 */
public interface AdjuntoService {

    /**
     * Retrieve all attachment entities from the system.
     *
     * @return a list of all {@link AdjuntoEntity} objects.
     *         Will return an empty list if no records are found.
     *
     * Assumption:
     * - Caller must handle the case when the list is empty.
     */
    List<AdjuntoEntity> findAll();

    /**
     * Retrieve a specific attachment by its unique identifier.
     *
     * @param id the unique identifier (primary key) of the attachment.
     * @return the corresponding {@link AdjuntoEntity}, or {@code null} if no record exists.
     *
     * Limitation:
     * - Returning {@code null} requires careful handling to avoid NullPointerException.
     */
    AdjuntoEntity findById(Long id);

    /**
     * Save a new attachment or update an existing one.
     *
     * @param adjunto the {@link AdjuntoEntity} to persist.
     *                Must contain valid data and not be null.
     *
     * Notes:
     * - JPA will decide whether to insert or update depending on entity state.
     */
    void save(AdjuntoEntity adjunto);

    /**
     * Delete an attachment by its unique identifier.
     *
     * @param id the unique identifier of the attachment to delete.
     *
     * Assumption:
     * - If the ID does not exist, the DAO layer may ignore the operation silently.
     */
    void deleteById(Long id);

    /**
     * Update an existing attachment entity with new data.
     *
     * @param adjunto the entity containing updated values.
     * @return the updated {@link AdjuntoEntity} after persistence.
     *
     * Notes:
     * - Requires that the entity already exists in the database.
     * - If the entity does not exist, JPA may insert it instead of updating.
     */
    AdjuntoEntity update(AdjuntoEntity adjunto);
}

/*
 * ===== Technical Summary =====
 * The AdjuntoService interface defines the core service contract
 * for managing attachment entities (AdjuntoEntity) within the system.
 *
 * Key Features:
 * - Provides CRUD operation signatures.
 * - Promotes a clean architecture by separating service layer from persistence details.
 * - Intended to be implemented by a Spring @Service class.
 *
 * Limitations & Assumptions:
 * - `findById` returns null if the record is not found (could be improved with Optional).
 * - `update` may insert instead of updating if entity state is not tracked by JPA.
 *
 * Use Case:
 * - Controllers and other higher-level services can call this interface
 *   to interact with attachments without directly depending on persistence APIs.
 */
