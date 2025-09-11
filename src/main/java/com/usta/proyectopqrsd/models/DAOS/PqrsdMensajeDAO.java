package com.usta.proyectopqrsd.models.DAOS;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.usta.proyectopqrsd.entities.PqrsdMensajeEntity;

/**
 * PqrsdMensajeDAO
 *
 * This interface serves as a Data Access Object (DAO) for the
 * {@link PqrsdMensajeEntity}, which represents messages or communications
 * exchanged within a PQRSd (Petitions, Complaints, Claims, Suggestions,
 * and Reports) case.
 *
 * Purpose:
 * - Provides CRUD operations for the "pqrsd_mensaje" table.
 * - Allows retrieval of all messages associated with a PQRSd, ordered by creation date.
 */
@Repository
public interface PqrsdMensajeDAO extends JpaRepository<PqrsdMensajeEntity, Long> {

    /**
     * Retrieves all messages linked to a specific PQRSd case, ordered by creation date (ascending).
     * This ensures that messages are displayed chronologically from the first to the most recent.
     *
     * @param idPqrsd the unique identifier (primary key) of the PQRSd case.
     * @return a {@link List} of {@link PqrsdMensajeEntity} objects representing
     *         the communication history of the case.
     *
     * Notes:
     * - The query uses Spring Data JPA’s derived query method naming conventions.
     * - Relies on the relationship between PqrsdMensajeEntity and PqrsdEntity
     *   through the "pqrsd.idPqrsd" field.
     * - Returns an empty list if the case has no associated messages.
     * - Chronological ordering is particularly useful for building conversation
     *   threads or displaying a timeline in the user interface.
     */
    List<PqrsdMensajeEntity> findByPqrsd_IdPqrsdOrderByFechaCreacionAsc(Long idPqrsd);
}

/*
 * ===== Technical Summary =====
 * The PqrsdMensajeDAO interface manages persistence and retrieval of messages
 * exchanged in a PQRSd case.
 *
 * Key Features:
 * - Inherits standard CRUD operations from JpaRepository.
 * - Defines a custom method to fetch all messages for a given case,
 *   sorted by creation date.
 *
 * Assumptions & Limitations:
 * - Assumes each message is linked to a PQRSd case via a foreign key relationship.
 * - Only provides chronological retrieval. If filtering by sender, type of message,
 *   or attachments is needed, additional query methods should be created.
 *
 * Use Case:
 * - Typically used when displaying the conversation history of a PQRSd case
 *   in the UI or when generating reports on communications.
 */
