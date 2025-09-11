package com.usta.proyectopqrsd.models.services;

import java.util.List;

import com.usta.proyectopqrsd.entities.PqrsdHistorialEstadoEntity;

/**
 * Service interface for managing PQRSD historical states (status changes).
 * 
 * This interface defines CRUD operations for PqrsdHistorialEstadoEntity
 * and additional methods for retrieving history related to a specific PQRSD.
 */
public interface PqrsdHistorialEstadoService {

    /**
     * Retrieve all historical state records from the database.
     *
     * @return List of PqrsdHistorialEstadoEntity objects
     */
    List<PqrsdHistorialEstadoEntity> findAll();

    /**
     * Retrieve a historical state by its ID.
     *
     * @param id The unique identifier of the historical state
     * @return The PqrsdHistorialEstadoEntity object if found, null otherwise
     */
    PqrsdHistorialEstadoEntity findById(Long id);

    /**
     * Save a new historical state record in the database.
     *
     * @param historial The PqrsdHistorialEstadoEntity object to save
     */
    void save(PqrsdHistorialEstadoEntity historial);

    /**
     * Delete a historical state record by its ID.
     *
     * @param id The unique identifier of the historical state to delete
     */
    void deleteById(Long id);

    /**
     * Update an existing historical state record.
     *
     * @param historial The updated PqrsdHistorialEstadoEntity object
     * @return The updated PqrsdHistorialEstadoEntity after saving
     */
    PqrsdHistorialEstadoEntity update(PqrsdHistorialEstadoEntity historial);

    /**
     * Retrieve all historical state records for a specific PQRSD.
     * 
     * This is useful to track the status changes over time for a single request.
     *
     * @param idPqrsd The unique identifier of the PQRSD request
     * @return List of PqrsdHistorialEstadoEntity objects related to the given PQRSD
     */
    List<PqrsdHistorialEstadoEntity> obtenerHistorialPorPqrsd(Long idPqrsd);
}
