package com.usta.proyectopqrsd.models.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.usta.proyectopqrsd.entities.AdjuntoEntity;
import com.usta.proyectopqrsd.models.DAOS.AdjuntoDAO;

/**
 * AdjuntoServiceImplement
 *
 * This class is the concrete implementation of the {@link AdjuntoService} interface.
 * It provides the business logic for managing {@link AdjuntoEntity} objects
 * (attachments in the system).
 *
 * Purpose:
 * - Implements service-layer methods for CRUD operations on attachments.
 * - Acts as a bridge between controllers and the persistence layer (AdjuntoDAO).
 *
 * Notes:
 * - Annotated with {@link Service} to be managed as a Spring bean.
 * - Uses {@link Transactional} to handle database transactions.
 *   - `readOnly = true` is applied for read operations to optimize performance.
 */
@Service
public class AdjuntoServiceImplement implements AdjuntoService {

    /**
     * Data Access Object (DAO) for attachments.
     * Provides persistence methods for {@link AdjuntoEntity}.
     * Spring will inject an implementation automatically at runtime.
     */
    @Autowired
    private AdjuntoDAO adjuntoDao;

    /**
     * Retrieve all attachment entities from the database.
     *
     * @return a list of all {@link AdjuntoEntity} objects,
     *         or an empty list if no records exist.
     *
     * Transactional Behavior:
     * - Marked as read-only since it does not modify the database state.
     */
    @Override
    @Transactional(readOnly = true)
    public List<AdjuntoEntity> findAll() {
        return adjuntoDao.findAll();
    }

    /**
     * Retrieve a specific attachment by its unique identifier.
     *
     * @param id the primary key of the attachment.
     * @return the {@link AdjuntoEntity} if found, or {@code null} if not present.
     *
     * Transactional Behavior:
     * - Marked as read-only since it only fetches data.
     *
     * Limitation:
     * - Returns {@code null} if not found; using {@link java.util.Optional} might be safer.
     */
    @Override
    @Transactional(readOnly = true)
    public AdjuntoEntity findById(Long id) {
        return adjuntoDao.findById(id).orElse(null);
    }

    /**
     * Persist a new attachment or update an existing one.
     *
     * @param adjunto the {@link AdjuntoEntity} to be saved.
     *                Must not be null and should contain valid data.
     *
     * Notes:
     * - JPA will determine whether this results in an insert or update,
     *   depending on the entity's persistence state.
     */
    @Override
    @Transactional
    public void save(AdjuntoEntity adjunto) {
        adjuntoDao.save(adjunto);
    }

    /**
     * Delete an attachment from the database by its unique identifier.
     *
     * @param id the primary key of the attachment to delete.
     *
     * Notes:
     * - If no record exists for the given ID, the DAO may silently ignore the request.
     */
    @Override
    @Transactional
    public void deleteById(Long id) {
        adjuntoDao.deleteById(id);
    }

    /**
     * Update an existing attachment entity in the database.
     *
     * @param adjunto the {@link AdjuntoEntity} containing updated values.
     * @return the updated {@link AdjuntoEntity} after persistence.
     *
     * Notes:
     * - Requires that the entity already exists in the database.
     * - If it does not exist, JPA may insert it instead of updating.
     */
    @Override
    @Transactional
    public AdjuntoEntity update(AdjuntoEntity adjunto) {
        return adjuntoDao.save(adjunto);
    }
}

/*
 * ===== Technical Summary =====
 * The AdjuntoServiceImplement class provides the service-layer implementation
 * for managing attachment entities (AdjuntoEntity). It uses AdjuntoDAO to perform
 * CRUD operations and is annotated with Spring’s @Service and @Transactional
 * to ensure proper transaction management.
 *
 * Key Features:
 * - Supports finding all, finding by ID, saving, deleting, and updating attachments.
 * - Differentiates read-only operations from modifying ones for efficiency.
 * - Encapsulates persistence logic, keeping controllers decoupled from the DAO.
 *
 * Limitations & Assumptions:
 * - `findById` returns null if not found (could be replaced with Optional).
 * - `update` may behave as insert if the entity is not recognized by JPA.
 *
 * Use Case:
 * - Controllers or higher-level services can call this service to manage
 *   attachments without directly handling database operations.
 */
