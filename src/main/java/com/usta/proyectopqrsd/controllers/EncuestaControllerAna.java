package com.usta.proyectopqrsd.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.usta.proyectopqrsd.entities.EncuestaEntity;
import com.usta.proyectopqrsd.models.services.EncuestaService;

/**
 * REST Controller for managing "Encuesta" (Survey) resources.
 *
 * Provides CRUD endpoints (Create, Read, Update, Delete) to manage surveys
 * stored in the system. Uses {@link EncuestaService} to interact with the data layer.
 *
 * Notes:
 * - Responses are wrapped with {@link ResponseEntity} for proper HTTP semantics.
 * - Includes basic error handling by returning HTTP 404 when an entity is not found.
 */
@RestController
@RequestMapping("/api/encuestas")
public class EncuestaControllerAna {

    @Autowired
    private EncuestaService encuestaService; // Service layer dependency for survey operations

    /**
     * Retrieves all surveys available in the system.
     *
     * @return a list of all {@link EncuestaEntity} objects
     */
    @GetMapping
    public List<EncuestaEntity> findAll() {
        return encuestaService.findAll();
    }

    /**
     * Retrieves a survey by its ID.
     *
     * @param id the unique identifier of the survey
     * @return HTTP 200 with the entity if found, or HTTP 404 if not found
     */
    @GetMapping("/{id}")
    public ResponseEntity<EncuestaEntity> findById(@PathVariable Long id) {
        EncuestaEntity entity = encuestaService.findById(id);
        if (entity == null) {
            return ResponseEntity.notFound().build(); // Return 404 if survey does not exist
        }
        return ResponseEntity.ok(entity); // Return 200 with the survey data
    }

    /**
     * Creates a new survey.
     *
     * @param entity the survey entity to be created (provided in request body)
     * @return HTTP 201 with the created entity
     */
    @PostMapping
    public ResponseEntity<EncuestaEntity> create(@RequestBody EncuestaEntity entity) {
        encuestaService.save(entity);
        return ResponseEntity.status(HttpStatus.CREATED).body(entity);
    }

    /**
     * Updates an existing survey by ID.
     *
     * @param id the unique identifier of the survey to update
     * @param entity the updated survey entity (provided in request body)
     * @return HTTP 200 with the updated entity if successful, or HTTP 404 if not found
     */
    @PutMapping("/{id}")
    public ResponseEntity<EncuestaEntity> update(@PathVariable Long id, @RequestBody EncuestaEntity entity) {
        EncuestaEntity existing = encuestaService.findById(id);
        if (existing == null) {
            return ResponseEntity.notFound().build(); // Return 404 if survey does not exist
        }
        entity.setIdEncuesta(id); // Ensure the entity ID matches the path variable
        EncuestaEntity updated = encuestaService.update(entity);
        return ResponseEntity.ok(updated);
    }

    /**
     * Deletes a survey by its ID.
     *
     * @param id the unique identifier of the survey to delete
     * @return HTTP 204 if deletion was successful, or HTTP 404 if survey not found
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        EncuestaEntity existing = encuestaService.findById(id);
        if (existing == null) {
            return ResponseEntity.notFound().build(); // Return 404 if survey does not exist
        }
        encuestaService.deleteById(id);
        return ResponseEntity.noContent().build(); // Return 204 with no content on success
    }
}

/*
 * --- Technical Summary ---
 * The EncuestaController class exposes a RESTful API to manage surveys (Encuestas).
 * It allows clients to:
 * - Retrieve all surveys
 * - Retrieve a survey by ID
 * - Create a new survey
 * - Update an existing survey
 * - Delete a survey by ID
 *
 * Error handling is basic: if a resource is not found, HTTP 404 is returned.
 * Service logic is delegated to EncuestaService, ensuring separation of concerns.
 */
