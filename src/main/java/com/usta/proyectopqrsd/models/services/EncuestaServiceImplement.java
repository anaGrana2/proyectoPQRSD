package com.usta.proyectopqrsd.models.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.usta.proyectopqrsd.entities.EncuestaEntity;
import com.usta.proyectopqrsd.models.DAOS.EncuestaDAO;

/**
 * Service implementation for managing survey (Encuesta) operations.
 * 
 * This class provides the business logic and persistence handling for 
 * {@link EncuestaEntity} objects, implementing the {@link EncuestaService} interface.
 * 
 * Notes:
 * - All methods that read data are annotated with @Transactional(readOnly = true) 
 *   for optimized read performance.
 * - All methods that modify data (save, delete, update) are transactional to ensure 
 *   data integrity.
 * - Uses {@link EncuestaDAO} as the underlying data access layer.
 */
@Service
public class EncuestaServiceImplement implements EncuestaService {

    @Autowired
    private EncuestaDAO encuestaDao;

    /**
     * Retrieve all surveys from the database.
     *
     * @return a list of {@link EncuestaEntity} objects. Returns an empty list if none found.
     */
    @Override
    @Transactional(readOnly = true)
    public List<EncuestaEntity> findAll() {
        return encuestaDao.findAll();
    }

    /**
     * Find a survey by its unique identifier.
     *
     * @param id the primary key of the survey to retrieve.
     * @return the {@link EncuestaEntity} if found, otherwise returns null.
     */
    @Override
    @Transactional(readOnly = true)
    public EncuestaEntity findById(Long id) {
        return encuestaDao.findById(id).orElse(null);
    }

    /**
     * Save a new survey to the database.
     *
     * @param encuesta the {@link EncuestaEntity} to persist. Must not be null.
     */
    @Override
    @Transactional
    public void save(EncuestaEntity encuesta) {
        encuestaDao.save(encuesta);
    }

    /**
     * Delete a survey by its unique identifier.
     *
     * @param id the primary key of the survey to delete.
     */
    @Override
    @Transactional
    public void deleteById(Long id) {
        encuestaDao.deleteById(id);
    }

    /**
     * Update an existing survey in the database.
     *
     * @param encuesta the {@link EncuestaEntity} containing updated data. 
     *                 Must reference an existing entity.
     * @return the updated {@link EncuestaEntity} after persistence.
     */
    @Override
    @Transactional
    public EncuestaEntity update(EncuestaEntity encuesta) {
        return encuestaDao.save(encuesta);
    }
}
