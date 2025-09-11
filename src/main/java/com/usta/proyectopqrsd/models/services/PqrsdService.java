package com.usta.proyectopqrsd.models.services;

import java.util.List;

import com.usta.proyectopqrsd.entities.PqrsdEntity;
import com.usta.proyectopqrsd.enums.EstadoPqrsd;

/**
 * Service interface for managing PQRSD (Petitions, Complaints, Claims, Suggestions, Denunciations) requests.
 * 
 * Defines the main operations for creating, updating, deleting, and querying PQRSD requests.
 */
public interface PqrsdService {

    /**
     * Retrieve all PQRSD requests from the database.
     * 
     * @return List of all PqrsdEntity objects
     */
    List<PqrsdEntity> findAll();
    
    /**
     * Save a new PQRSD request.
     * 
     * @param pqrsd The PqrsdEntity object to be saved
     */
    void save(PqrsdEntity pqrsd);

    /**
     * Delete a PQRSD request by its unique identifier.
     * 
     * @param id The ID of the PQRSD to delete
     */
    void deleteById(Long id);

    /**
     * Update an existing PQRSD request.
     * 
     * @param pqrsd The PqrsdEntity object containing updated information
     * @return The updated PqrsdEntity
     */
    PqrsdEntity update(PqrsdEntity pqrsd);

    // ---------------- Query Operations ----------------

    /**
     * Consult a specific PQRSD request using radicado number and user identification.
     * Supports anonymous queries if esAnonimo is true.
     * 
     * @param radicado The unique radicado number of the PQRSD
     * @param identificacion The user's identification number (nullable if anonymous)
     * @param esAnonimo Boolean flag indicating if the consultation is anonymous
     * @return The matching PqrsdEntity, or null if not found
     */
    PqrsdEntity consultarPqrsd(String radicado, String identificacion, boolean esAnonimo);

    /**
     * Find a PQRSD request by its database ID.
     * 
     * @param id Unique identifier of the PQRSD
     * @return The matching PqrsdEntity, or null if not found
     */
    PqrsdEntity findById(Long id);

    /**
     * Update the status of a PQRSD request and optionally attach a comment by a specific employee.
     * 
     * @param pqrsd The PqrsdEntity to update
     * @param nuevoEstado The new state of the PQRSD (from EstadoPqrsd enum)
     * @param idFuncionario ID of the employee updating the status
     * @param comentario Optional comment associated with the status change
     */
    void actualizarEstado(PqrsdEntity pqrsd, EstadoPqrsd nuevoEstado, Long idFuncionario, String comentario);
}
