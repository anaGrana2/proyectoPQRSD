package com.usta.proyectopqrsd.controllers;

import com.usta.proyectopqrsd.entities.PqrsdHistorialEstadoEntity;
import com.usta.proyectopqrsd.models.services.PqrsdHistorialEstadoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * REST Controller for managing "PqrsdHistorialEstado" resources.
 *
 * This controller exposes endpoints to perform CRUD operations 
 * on the history of states associated with PQRSd (Petitions, Complaints, 
 * Claims, Suggestions, and Reports). The historical states track 
 * the evolution and status changes of a given PQRSd.
 *
 * Notes:
 * - Delegates business logic and persistence to {@link PqrsdHistorialEstadoService}.
 * - Uses REST best practices with proper HTTP status codes.
 */
@RestController
@RequestMapping("/api/pqrsd-historial")
public class PqrsdHistorialEstadoController {

    @Autowired
    private PqrsdHistorialEstadoService historialService; // Service for managing state history

    /**
     * Retrieves all PQRSd history state records.
     *
     * @return a list of {@link PqrsdHistorialEstadoEntity} objects.
     */
    @GetMapping
    public List<PqrsdHistorialEstadoEntity> findAll() {
        return historialService.findAll();
    }

    /**
     * Retrieves a specific PQRSd history state record by its ID.
     *
     * @param id the unique identifier of the history state record.
     * @return HTTP 200 with the entity if found, or HTTP 404 if not found.
     */
    @GetMapping("/{id}")
    public ResponseEntity<PqrsdHistorialEstadoEntity> findById(@PathVariable Long id) {
        PqrsdHistorialEstadoEntity entity = historialService.findById(id);
        if (entity == null) {
            return ResponseEntity.notFound().build(); // Return 404 if no record exists
        }
        return ResponseEntity.ok(entity);
    }

    /**
     * Creates a new PQRSd history state record.
     *
     * @param entity the {@link PqrsdHistorialEstadoEntity} to be created, provided in the request body.
     * @return HTTP 201 with the created entity.
     */
    @PostMapping
    public ResponseEntity<PqrsdHistorialEstadoEntity> create(@RequestBody PqrsdHistorialEstadoEntity entity) {
        historialService.save(entity);
        return ResponseEntity.status(HttpStatus.CREATED).body(entity);
    }

    /**
     * Updates an existing PQRSd history state record by ID.
     *
     * @param id the unique identifier of the record to update.
     * @param entity the updated entity provided in the request body.
     * @return HTTP 200 with the updated entity, or HTTP 404 if not found.
     */
    @PutMapping("/{id}")
    public ResponseEntity<PqrsdHistorialEstadoEntity> update(@PathVariable Long id, @RequestBody PqrsdHistorialEstadoEntity entity) {
        PqrsdHistorialEstadoEntity existing = historialService.findById(id);
        if (existing == null) {
            return ResponseEntity.notFound().build(); // Return 404 if no record exists
        }
        entity.setIdHistorial(id); // Ensure entity is updated with correct ID
        PqrsdHistorialEstadoEntity updated = historialService.update(entity);
        return ResponseEntity.ok(updated);
    }

    /**
     * Deletes a PQRSd history state record by ID.
     *
     * @param id the unique identifier of the record to delete.
     * @return HTTP 204 if successfully deleted, or HTTP 404 if not found.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        PqrsdHistorialEstadoEntity existing = historialService.findById(id);
        if (existing == null) {
            return ResponseEntity.notFound().build(); // Return 404 if no record exists
        }
        historialService.deleteById(id);
        return ResponseEntity.noContent().build(); // Return 204 (No Content) after successful deletion
    }
}

/*
 * --- Technical Summary ---
 * The PqrsdHistorialEstadoController provides a RESTful API for managing 
 * the history of state changes in PQRSd cases.
 *
 * Features:
 * - Retrieve all history records
 * - Retrieve a specific history record by ID
 * - Create new history records
 * - Update existing history records
 * - Delete history records
 *
 * This ensures traceability of the PQRSd lifecycle, making it possible 
 * to track its evolution over time.
 */
