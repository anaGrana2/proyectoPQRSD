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

import com.usta.proyectopqrsd.entities.PqrsdEntity;
import com.usta.proyectopqrsd.models.services.PqrsdService;

/**
 * REST Controller for managing "PQRSd" resources.
 *
 * PQRSd is commonly used in customer service contexts (Petitions, Complaints, 
 * Claims, Suggestions, and Reports). This controller provides CRUD operations
 * to manage PQRSd records through a RESTful API.
 *
 * Notes:
 * - Each endpoint handles standard HTTP methods (GET, POST, PUT, DELETE).
 * - It delegates the business logic and persistence operations to {@link PqrsdService}.
 * - Proper HTTP status codes are returned (200, 201, 204, 404).
 */
@RestController
@RequestMapping("/api/pqrsd")
public class PqrsdControllerAna {

    @Autowired
    private PqrsdService pqrsdService; // Service dependency for handling PQRSd operations

    /**
     * Retrieves all PQRSd records from the system.
     *
     * @return a list of all {@link PqrsdEntity} objects stored in the database.
     */
    @GetMapping
    public List<PqrsdEntity> findAll() {
        return pqrsdService.findAll();
    }

    /**
     * Retrieves a specific PQRSd record by ID.
     *
     * @param id the unique identifier of the PQRSd record.
     * @return HTTP 200 with the PQRSd entity if found, or HTTP 404 if not found.
     */
    @GetMapping("/{id}")
    public ResponseEntity<PqrsdEntity> findById(@PathVariable Long id) {
        PqrsdEntity entity = pqrsdService.findById(id);
        if (entity == null) {
            return ResponseEntity.notFound().build(); // Return 404 if not found
        }
        return ResponseEntity.ok(entity); // Return 200 with entity data
    }

    /**
     * Creates a new PQRSd record.
     *
     * @param entity the PQRSd entity provided in the request body.
     * @return HTTP 201 with the created entity.
     */
    @PostMapping
    public ResponseEntity<PqrsdEntity> create(@RequestBody PqrsdEntity entity) {
        pqrsdService.save(entity);
        return ResponseEntity.status(HttpStatus.CREATED).body(entity);
    }

    /**
     * Updates an existing PQRSd record by ID.
     *
     * @param id the unique identifier of the PQRSd record to update.
     * @param entity the updated entity provided in the request body.
     * @return HTTP 200 with the updated entity if successful, or HTTP 404 if not found.
     */
    @PutMapping("/{id}")
    public ResponseEntity<PqrsdEntity> update(@PathVariable Long id, @RequestBody PqrsdEntity entity) {
        PqrsdEntity existing = pqrsdService.findById(id);
        if (existing == null) {
            return ResponseEntity.notFound().build(); // Return 404 if not found
        }
        entity.setIdPqrsd(id); // Ensure the entity has the correct ID
        PqrsdEntity updated = pqrsdService.update(entity);
        return ResponseEntity.ok(updated);
    }

    /**
     * Deletes a PQRSd record by ID.
     *
     * @param id the unique identifier of the PQRSd record to delete.
     * @return HTTP 204 if deletion was successful, or HTTP 404 if not found.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        PqrsdEntity existing = pqrsdService.findById(id);
        if (existing == null) {
            return ResponseEntity.notFound().build(); // Return 404 if not found
        }
        pqrsdService.deleteById(id);
        return ResponseEntity.noContent().build(); // Return 204 (No Content) if deletion successful
    }
}

/*
 * --- Technical Summary ---
 * The PqrsdController exposes a RESTful API for managing PQRSd records
 * (Petitions, Complaints, Claims, Suggestions, Reports).
 * It allows clients to:
 * - Retrieve all PQRSd records
 * - Retrieve a single PQRSd by ID
 * - Create new PQRSd records
 * - Update existing PQRSd records
 * - Delete PQRSd records
 *
 * The controller follows REST conventions, ensuring proper use of HTTP status codes.
 * Business logic and data persistence are abstracted into PqrsdService.
 */
