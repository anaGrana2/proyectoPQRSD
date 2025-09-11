package com.usta.proyectopqrsd.models.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.usta.proyectopqrsd.entities.PqrsdHistorialEstadoEntity;
import com.usta.proyectopqrsd.models.DAOS.PqrsdHistorialEstadoDAO;

/**
 * Implementation of the PqrsdHistorialEstadoService interface.
 * 
 * This service provides transactional business logic for managing historical
 * states (status changes) of PQRSD requests.
 * It interacts with the PqrsdHistorialEstadoDAO for database operations.
 */
@Service
public class PqrsdHistorialEstadoServiceImplement implements PqrsdHistorialEstadoService {

    @Autowired
    private PqrsdHistorialEstadoDAO pqrsdHistorialEstadoDao;

    /**
     * Retrieve all historical state records from the database.
     *
     * @return List of all PqrsdHistorialEstadoEntity objects
     */
    @Override
    @Transactional(readOnly = true)
    public List<PqrsdHistorialEstadoEntity> findAll() {
        return pqrsdHistorialEstadoDao.findAll();
    }

    /**
     * Retrieve a historical state record by its unique ID.
     *
     * @param id Unique identifier of the historical state
     * @return PqrsdHistorialEstadoEntity if found, otherwise null
     */
    @Override
    @Transactional(readOnly = true)
    public PqrsdHistorialEstadoEntity findById(Long id) {
        return pqrsdHistorialEstadoDao.findById(id).orElse(null);
    }

    /**
     * Save a new historical state record to the database.
     *
     * @param historial The PqrsdHistorialEstadoEntity object to save
     */
    @Override
    @Transactional
    public void save(PqrsdHistorialEstadoEntity historial) {
        pqrsdHistorialEstadoDao.save(historial);
    }

    /**
     * Delete a historical state record from the database by its ID.
     *
     * @param id Unique identifier of the historical state to delete
     */
    @Override
    @Transactional
    public void deleteById(Long id) {
        pqrsdHistorialEstadoDao.deleteById(id);
    }

    /**
     * Update an existing historical state record.
     *
     * @param historial The updated PqrsdHistorialEstadoEntity object
     * @return The updated PqrsdHistorialEstadoEntity after saving
     */
    @Override
    @Transactional
    public PqrsdHistorialEstadoEntity update(PqrsdHistorialEstadoEntity historial) {
        return pqrsdHistorialEstadoDao.save(historial);
    }

    /**
     * Retrieve all historical state records for a specific PQRSD request.
     * 
     * This allows tracking all status changes over time for a given request.
     *
     * @param idPqrsd Unique identifier of the PQRSD request
     * @return List of PqrsdHistorialEstadoEntity objects related to the PQRSD
     */
    @Override
    public List<PqrsdHistorialEstadoEntity> obtenerHistorialPorPqrsd(Long idPqrsd) {
        return pqrsdHistorialEstadoDao.findByPqrsd_IdPqrsdOrderByFechaCambioAsc(idPqrsd);
    }
}
