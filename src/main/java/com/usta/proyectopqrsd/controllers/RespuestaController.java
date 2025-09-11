package com.usta.proyectopqrsd.controllers; 

// Import required classes and annotations for REST API handling
import com.usta.proyectopqrsd.entities.RespuestaEntity;
import com.usta.proyectopqrsd.models.services.RespuestaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * REST Controller for managing "Respuesta" (Response) entities.
 * 
 * This controller exposes CRUD (Create, Read, Update, Delete) operations for handling responses
 * that are associated with the PQRSD (Petitions, Complaints, Claims, Suggestions, and Denunciations) process.
 * 
 * Assumptions:
 * - Each response is persisted as a RespuestaEntity in the database.
 * - The service layer (RespuestaService) abstracts the data access logic.
 * - Basic error handling is implemented (e.g., returning 404 when entity not found).
 */
@RestController
@RequestMapping("/api/respuestas") // Base URL path for all endpoints in this controller
public class RespuestaController {

    // Service layer responsible for handling business logic and persistence
    @Autowired
    private RespuestaService respuestaService;

    /**
     * Retrieve all responses from the database.
     * 
     * @return List of all RespuestaEntity objects.
     */
    @GetMapping
    public List<RespuestaEntity> findAll() {
        return respuestaService.findAll();
    }

    /**
     * Retrieve a specific response by its ID.
     * 
     * @param id The unique identifier of the response to be fetched.
     * @return 200 OK with the response entity if found, otherwise 404 Not Found.
     */
    @GetMapping("/{id}")
    public ResponseEntity<RespuestaEntity> findById(@PathVariable Long id) {
        RespuestaEntity entity = respuestaService.findById(id);
        if (entity == null) {
            return ResponseEntity.notFound().build(); // Return 404 if no response exists with given ID
        }
        return ResponseEntity.ok(entity);
    }

    /**
     * Create a new response entry in the database.
     * 
     * @param entity The RespuestaEntity object received in the request body.
     * @return 201 Created with the created entity in the response body.
     */
    @PostMapping
    public ResponseEntity<RespuestaEntity> create(@RequestBody RespuestaEntity entity) {
        respuestaService.save(entity);
        return ResponseEntity.status(HttpStatus.CREATED).body(entity);
    }

    /**
     * Update an existing response entry in the database.
     * 
     * @param id The unique identifier of the response to be updated.
     * @param entity The updated RespuestaEntity data sent in the request body.
     * @return 200 OK with the updated entity if the response exists, otherwise 404 Not Found.
     */
    @PutMapping("/{id}")
    public ResponseEntity<RespuestaEntity> update(@PathVariable Long id, @RequestBody RespuestaEntity entity) {
        RespuestaEntity existing = respuestaService.findById(id);
        if (existing == null) {
            return ResponseEntity.notFound().build(); // Return 404 if trying to update a non-existing entity
        }
        entity.setIdRespuesta(id); // Ensure the ID matches the path variable
        RespuestaEntity updated = respuestaService.update(entity);
        return ResponseEntity.ok(updated);
    }

    /**
     * Delete an existing response from the database.
     * 
     * @param id The unique identifier of the response to be deleted.
     * @return 204 No Content if successfully deleted, otherwise 404 Not Found.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        RespuestaEntity existing = respuestaService.findById(id);
        if (existing == null) {
            return ResponseEntity.notFound().build(); // Return 404 if no entity exists with given ID
        }
        respuestaService.deleteById(id);
        return ResponseEntity.noContent().build(); // 204 status when deletion succeeds
    }
}

/**
 * Summary:
 * The RespuestaController class provides REST endpoints for managing response entities (RespuestaEntity).
 * It supports retrieving all responses, fetching a single response by ID, creating new responses,
 * updating existing ones, and deleting responses. The controller delegates all business logic
 * and persistence tasks to the RespuestaService. This is a standard Spring Boot CRUD controller
 * for handling response-related data in the PQRSD system.
 */
