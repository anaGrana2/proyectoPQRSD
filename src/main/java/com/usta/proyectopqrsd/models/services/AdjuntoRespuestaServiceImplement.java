package com.usta.proyectopqrsd.models.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.usta.proyectopqrsd.entities.AdjuntoRespuestaEntity;
import com.usta.proyectopqrsd.models.DAOS.AdjuntoRespuestaDAO;

/**
 * AdjuntoRespuestaServiceImplement
 *
 * This class provides the implementation of the {@link AdjuntoRespuestaService} interface.
 * It acts as the service layer for managing {@link AdjuntoRespuestaEntity} objects,
 * coordinating database operations through the {@link AdjuntoRespuestaDAO}.
 *
 * Purpose:
 * - Encapsulates business logic for handling attachments linked to responses.
 * - Provides transactional context for database operations.
 *
 * Notes:
 * - Annotated with {@code @Service} to indicate it's a Spring-managed service component.
 * - Uses {@code @Transactional} to ensure database consistency and handle transactions.
 * - Delegates persistence operations directly to the DAO.
 */
@Service
public class AdjuntoRespuestaServiceImplement implements AdjuntoRespuestaService {

    /**
     * DAO (Data Access Object) for performing CRUD operations on {@link AdjuntoRespuestaEntity}.
     * Automatically injected by Spring using {@code @Autowired}.
     */
    @Autowired
    private AdjuntoRespuestaDAO adjuntoRespuestaDao;

    /**
     * Retrieve all attachments stored in the system.
     *
     * @return a list of all {@link AdjuntoRespuestaEntity} objects.
     *         Returns an empty list if no attachments exist.
     *
     * Transactional Behavior:
     * - Marked as {@code readOnly = true} because no modifications are performed.
     */
    @Override
    @Transactional(readOnly = true)
    public List<AdjuntoRespuestaEntity> findAll() {
        return adjuntoRespuestaDao.findAll();
    }

    /**
     * Retrieve a single attachment by its unique identifier.
     *
     * @param id the unique identifier (primary key) of the attachment.
     * @return the corresponding {@link AdjuntoRespuestaEntity}, or {@code null} if not found.
     *
     * Notes:
     * - Returning {@code null} may require careful handling by the caller
     *   to avoid {@code NullPointerException}.
     */
    @Override
    @Transactional(readOnly = true)
    public AdjuntoRespuestaEntity findById(Long id) {
        return adjuntoRespuestaDao.findById(id).orElse(null);
    }

    /**
     * Persist a new attachment or update an existing one.
     *
     * @param adjuntoRespuesta the attachment entity to be saved.
     *                         Must not be null and should contain valid data.
     *
     * Transactional Behavior:
     * - Marked as read/write to allow insertion or update.
     */
    @Override
    @Transactional
    public void save(AdjuntoRespuestaEntity adjuntoRespuesta) {
        adjuntoRespuestaDao.save(adjuntoRespuesta);
    }

    /**
     * Delete an attachment by its unique identifier.
     *
     * @param id the unique identifier of the attachment to delete.
     *
     * Notes:
     * - If the id does not exist, the operation is ignored silently by JPA.
     */
    @Override
    @Transactional
    public void deleteById(Long id) {
        adjuntoRespuestaDao.deleteById(id);
    }

    /**
     * Update an existing attachment with new data.
     *
     * @param adjuntoRespuesta the entity with updated fields.
     * @return the updated {@link AdjuntoRespuestaEntity} after persistence.
     *
     * Notes:
     * - Requires that the entity already exists in the database.
     * - If the entity does not exist, JPA may insert a new record instead of updating.
     */
    @Override
    @Transactional
    public AdjuntoRespuestaEntity update(AdjuntoRespuestaEntity adjuntoRespuesta) {
        return adjuntoRespuestaDao.save(adjuntoRespuesta);
    }
}

/*
 * ===== Technical Summary =====
 * The AdjuntoRespuestaServiceImplement class is the concrete service implementation
 * for managing response attachments (AdjuntoRespuestaEntity).
 *
 * Key Features:
 * - Provides CRUD operations through DAO delegation.
 * - Uses Spring's @Service and @Transactional annotations for service behavior and transaction handling.
 * - Ensures separation of concerns between persistence and business logic layers.
 *
 * Assumptions & Limitations:
 * - `findById` returns null if not found (could be improved with exception handling).
 * - `update` relies on JPA behavior: may insert if the entity does not exist.
 *
 * Use Case:
 * - Used by controllers or higher-level services to manage file attachments
 *   linked to responses in the PQRSD system.
 */
