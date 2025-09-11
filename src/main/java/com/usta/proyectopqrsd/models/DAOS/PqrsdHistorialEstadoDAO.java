package com.usta.proyectopqrsd.models.DAOS;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.usta.proyectopqrsd.entities.PqrsdHistorialEstadoEntity;

/**
 * PqrsdHistorialEstadoDAO
 *
 * This interface serves as a Data Access Object (DAO) for the
 * {@link PqrsdHistorialEstadoEntity}, which represents the historical
 * records of status changes for a PQRSd (Petitions, Complaints,
 * Claims, Suggestions, and Reports).
 *
 * Purpose:
 * - Provides CRUD operations for the "pqrsd_historial_estado" table.
 * - Supports queries for retrieving the chronological history of state changes
 *   associated with a given PQRSd case.
 */
@Repository
public interface PqrsdHistorialEstadoDAO extends JpaRepository<PqrsdHistorialEstadoEntity, Long> {

    /**
     * Retrieves the full state change history of a specific PQRSd record,
     * ordered by the date of change in ascending order (oldest to newest).
     *
     * @param idPqrsd the unique identifier (primary key) of the PQRSd case.
     * @return a {@link List} of {@link PqrsdHistorialEstadoEntity} objects
     *         representing each recorded state change for the given case.
     *
     * Notes:
     * - Uses Spring Data JPA's derived query naming convention to automatically
     *   generate the query.
     * - The method assumes the entity has a relationship to PqrsdEntity via "pqrsd.idPqrsd".
     * - Sorting ensures the history is presented in chronological order, which
     *   is critical for auditing and case tracking.
     * - If no history exists for the provided PQRSd id, the method returns an empty list.
     */
    List<PqrsdHistorialEstadoEntity> findByPqrsd_IdPqrsdOrderByFechaCambioAsc(Long idPqrsd);
}

/*
 * ===== Technical Summary =====
 * The PqrsdHistorialEstadoDAO interface manages persistence and retrieval
 * of status change histories for PQRSd cases.
 *
 * Key Features:
 * - Inherits standard CRUD operations from JpaRepository.
 * - Defines a custom query method to retrieve state changes for a PQRSd,
 *   ordered by change date.
 *
 * Assumptions & Limitations:
 * - Relies on entity relationships between PqrsdHistorialEstadoEntity and PqrsdEntity.
 * - Only provides retrieval of the full chronological history. If filtering by
 *   status type or date ranges is required, additional query methods would need
 *   to be implemented.
 */
