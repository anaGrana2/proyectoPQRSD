package com.usta.proyectopqrsd.models.services;

import java.util.List;

import com.usta.proyectopqrsd.entities.EncuestaEntity;

/**
 * Service interface for managing survey-related operations (Encuesta).
 * 
 * This interface defines the contract for CRUD operations on {@link EncuestaEntity}.
 * Implementations of this service will provide the business logic and persistence 
 * handling for surveys.
 *
 * Notes:
 * - This is only a contract (interface), not an implementation.
 * - It follows the standard CRUD pattern (Create, Read, Update, Delete).
 * - Methods assume that data validation and error handling may be 
 *   performed in the implementation layer.
 */
public interface EncuestaService {

    /**
     * Retrieve all surveys from the data source.
     *
     * @return a list of all {@link EncuestaEntity} objects. 
     *         Returns an empty list if no surveys exist.
     */
    List<EncuestaEntity> findAll();

    /**
     * Find a specific survey by its unique identifier.
     *
     * @param id the unique identifier (primary key) of the survey.
     * @return the {@link EncuestaEntity} that matches the provided id,
     *         or null if no survey is found.
     */
    EncuestaEntity findById(Long id);

    /**
     * Save a new survey or persist an existing one in the data source.
     *
     * @param encuesta the {@link EncuestaEntity} to be saved. 
     *                 Must not be null and should contain valid data.
     */
    void save(EncuestaEntity encuesta);

    /**
     * Delete a survey by its unique identifier.
     *
     * @param id the unique identifier (primary key) of the survey to be deleted.
     *           If no entity exists with the given id, the implementation 
     *           may silently ignore or throw an exception.
     */
    void deleteById(Long id);

    /**
     * Update an existing survey in the data source.
     *
     * @param encuesta the {@link EncuestaEntity} containing updated survey data. 
     *                 It must reference an existing entity.
     * @return the updated {@link EncuestaEntity} after persistence.
     */
    EncuestaEntity update(EncuestaEntity encuesta);
}
