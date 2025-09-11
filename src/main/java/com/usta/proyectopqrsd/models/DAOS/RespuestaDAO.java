package com.usta.proyectopqrsd.models.DAOS;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.usta.proyectopqrsd.entities.PqrsdEntity;
import com.usta.proyectopqrsd.entities.RespuestaEntity;

/**
 * RespuestaDAO
 *
 * This interface acts as a Data Access Object (DAO) for the
 * {@link RespuestaEntity}, which represents responses provided
 * to a PQRSd (Petitions, Complaints, Claims, Suggestions, and Reports) case.
 *
 * Purpose:
 * - Provides CRUD operations for the "respuesta" table through JpaRepository.
 * - Defines custom queries to retrieve responses associated with a PQRSd case,
 *   ordered by their creation/response date.
 */
@Repository
public interface RespuestaDAO extends JpaRepository<RespuestaEntity, Long> {
    
    /**
     * Retrieves all responses associated with a specific PQRSd case, ordered by response date (ascending).
     * Useful for displaying the chronological history of how a case was answered.
     *
     * @param idPqrsd the unique identifier (primary key) of the PQRSd case.
     * @return a {@link List} of {@link RespuestaEntity} objects ordered by response date.
     *
     * Notes:
     * - Returns an empty list if the PQRSd has no registered responses.
     * - Uses derived query conventions provided by Spring Data JPA.
     */
    List<RespuestaEntity> findByPqrsd_IdPqrsdOrderByFechaRespuestaAsc(Long idPqrsd);

    /**
     * Retrieves all responses for a given PQRSd case entity, ordered by response date (ascending).
     * This variant accepts the full {@link PqrsdEntity} object instead of just the case ID.
     *
     * @param pqrsd the {@link PqrsdEntity} instance representing the case.
     * @return a {@link List} of {@link RespuestaEntity} objects ordered chronologically.
     *
     * Notes:
     * - Useful when the full PQRSd entity is already available in memory, avoiding the need
     *   to extract and pass the ID separately.
     * - Returns an empty list if no responses are found for the given case.
     */
    List<RespuestaEntity> findByPqrsdOrderByFechaRespuestaAsc(PqrsdEntity pqrsd);
}

/*
 * ===== Technical Summary =====
 * The RespuestaDAO interface provides persistence and retrieval logic for responses
 * linked to PQRSd cases. It extends JpaRepository, inheriting standard CRUD
 * operations, and adds custom query methods to fetch case responses in chronological order.
 *
 * Key Features:
 * - Retrieve responses by PQRSd case ID.
 * - Retrieve responses directly via PQRSd entity reference.
 * - Always sorts responses by response date (ascending), which helps display
 *   the response history clearly in user interfaces or reports.
 *
 * Assumptions & Limitations:
 * - Assumes that each response is tied to one and only one PQRSd case.
 * - Ordering is strictly chronological; additional filtering (e.g., by responder role,
 *   response type, or content) is not supported here but could be added if needed.
 *
 * Use Case:
 * - Typically used when displaying the case detail view to show the timeline of responses
 *   given to a citizen’s request, complaint, or suggestion.
 */
