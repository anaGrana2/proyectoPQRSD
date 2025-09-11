package com.usta.proyectopqrsd.models.DAOS;

import com.usta.proyectopqrsd.entities.PqrsdEntity;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * PqrsdDAO
 *
 * This interface is a Data Access Object (DAO) that manages persistence operations
 * for the {@link PqrsdEntity} using Spring Data JPA.
 *
 * Purpose:
 * - Provides CRUD operations for the "pqrsd" table (Petitions, Complaints, Claims, 
 *   Suggestions, and Reports system).
 * - Encapsulates access to PqrsdEntity data without exposing JPA implementation details.
 */
@Repository
public interface PqrsdDAO extends JpaRepository<PqrsdEntity, Long> {

    /**
     * Retrieves a PqrsdEntity by its unique "radicado" (official filing/tracking code).
     *
     * @param radicado the unique tracking number of the PQRSd request.
     * @return an {@link Optional} containing the PqrsdEntity if found,
     *         or an empty Optional if no record matches the provided radicado.
     *
     * Notes:
     * - This method is useful for searching PQRSd cases by their official identifier
     *   rather than primary key (id).
     * - Optional helps prevent NullPointerExceptions by enforcing safe access.
     */
    Optional<PqrsdEntity> findByRadicado(String radicado);
}

/*
 * ===== Technical Summary =====
 * The PqrsdDAO interface defines database operations for PqrsdEntity.
 *
 * Key Features:
 * - Inherits CRUD methods from JpaRepository (save, findById, findAll, delete, etc.).
 * - Adds a custom query method: findByRadicado(), enabling lookup of PQRSd records
 *   by their unique radicado code.
 *
 * Assumptions & Limitations:
 * - Relies on Spring Data JPA's derived query mechanism (method name parsing).
 * - Only provides a single custom query. More complex searches (by state, type, user, etc.)
 *   would require adding additional methods or JPQL queries.
 */
