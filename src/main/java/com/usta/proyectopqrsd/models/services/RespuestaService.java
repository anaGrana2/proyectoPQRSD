package com.usta.proyectopqrsd.models.services;

import java.util.List;

import org.springframework.web.multipart.MultipartFile;

import com.usta.proyectopqrsd.entities.PqrsdEntity;
import com.usta.proyectopqrsd.entities.RespuestaEntity;

/**
 * Interface for managing responses (RespuestaEntity) associated with PQRSD requests.
 * 
 * Provides methods for basic CRUD operations, retrieving responses by PQRSD,
 * and registering new responses with optional file attachments.
 */
public interface RespuestaService {

    // ---------------- Basic CRUD Operations ----------------

    /**
     * Retrieve all responses in the system.
     * 
     * @return List of RespuestaEntity objects
     */
    List<RespuestaEntity> findAll();

    /**
     * Find a specific response by its ID.
     * 
     * @param id Unique identifier of the response
     * @return RespuestaEntity if found, otherwise null
     */
    RespuestaEntity findById(Long id);

    /**
     * Save a new response to the database.
     * 
     * @param respuesta The RespuestaEntity to save
     */
    void save(RespuestaEntity respuesta);

    /**
     * Delete a response by its ID.
     * 
     * @param id Unique identifier of the response to delete
     */
    void deleteById(Long id);

    /**
     * Update an existing response.
     * 
     * @param respuesta The RespuestaEntity containing updated data
     * @return The updated RespuestaEntity
     */
    RespuestaEntity update(RespuestaEntity respuesta);

    // ---------------- PQRSD-specific Operations ----------------

    /**
     * Retrieve all responses associated with a specific PQRSD request by its ID.
     * 
     * @param idPqrsd The ID of the PQRSD request
     * @return List of RespuestaEntity objects linked to the given PQRSD
     */
    List<RespuestaEntity> obtenerRespuestasPorPqrsd(Long idPqrsd);

    /**
     * List all responses for a given PQRSD entity.
     * 
     * @param pqrsd The PqrsdEntity for which responses are listed
     * @return List of RespuestaEntity objects
     */
    List<RespuestaEntity> listarRespuestasPorPqrsd(PqrsdEntity pqrsd);

    /**
     * Register a new response for a PQRSD request.
     * This can include text content, mark it as final, and optionally attach a file.
     * 
     * @param pqrsd The PQRSD request entity to which the response belongs
     * @param idFuncionario The ID of the employee creating the response
     * @param texto The text content of the response
     * @param esFinal Boolean flag indicating if this is the final response
     * @param archivo Optional file attachment (MultipartFile)
     * @return The newly created RespuestaEntity
     * @throws Exception If file upload fails or other persistence errors occur
     */
    RespuestaEntity registrarRespuesta(PqrsdEntity pqrsd, Long idFuncionario, String texto, boolean esFinal, MultipartFile archivo) throws Exception;
}
