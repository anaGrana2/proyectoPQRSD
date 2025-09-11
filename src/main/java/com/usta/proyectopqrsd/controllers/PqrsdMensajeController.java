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

import com.usta.proyectopqrsd.entities.PqrsdMensajeEntity;
import com.usta.proyectopqrsd.models.services.PqrsdMensajeService;

/**
 * REST Controller for managing "PQRSd Messages".
 *
 * This controller exposes endpoints to perform CRUD operations 
 * on messages associated with PQRSd (Petitions, Complaints, Claims, 
 * Suggestions, and Reports).
 *
 * Notes:
 * - Messages can contain information exchanged between officials and users.
 * - Relies on {@link PqrsdMensajeService} for persistence and business logic.
 */
@RestController
@RequestMapping("/api/mensajes")
public class PqrsdMensajeController {

    @Autowired
    private PqrsdMensajeService mensajeService; // Service layer dependency for message operations

    /**
     * Retrieves all PQRSd messages from the system.
     *
     * @return a list of {@link PqrsdMensajeEntity}.
     */
    @GetMapping
    public List<PqrsdMensajeEntity> findAll() {
        return mensajeService.findAll();
    }

    /**
     * Retrieves a specific PQRSd message by its ID.
     *
     * @param id the unique identifier of the message.
     * @return HTTP 200 with the entity if found, or HTTP 404 if not found.
     */
    @GetMapping("/{id}")
    public ResponseEntity<PqrsdMensajeEntity> findById(@PathVariable Long id) {
        PqrsdMensajeEntity entity = mensajeService.findById(id);
        if (entity == null) {
            return ResponseEntity.notFound().build(); // 404 if message does not exist
        }
        return ResponseEntity.ok(entity);
    }

    /**
     * Creates a new PQRSd message.
     *
     * @param entity the {@link PqrsdMensajeEntity} provided in the request body.
     * @return HTTP 201 with the created entity.
     */
    @PostMapping
    public ResponseEntity<PqrsdMensajeEntity> create(@RequestBody PqrsdMensajeEntity entity) {
        mensajeService.save(entity);
        return ResponseEntity.status(HttpStatus.CREATED).body(entity);
    }

    /**
     * Updates an existing PQRSd message by ID.
     *
     * @param id the unique identifier of the message to update.
     * @param entity the updated message details provided in the request body.
     * @return HTTP 200 with the updated entity, or HTTP 404 if not found.
     */
    @PutMapping("/{id}")
    public ResponseEntity<PqrsdMensajeEntity> update(@PathVariable Long id, @RequestBody PqrsdMensajeEntity entity) {
        PqrsdMensajeEntity existing = mensajeService.findById(id);
        if (existing == null) {
            return ResponseEntity.notFound().build(); // 404 if the message does not exist
        }
        entity.setIdMensaje(id); // Ensure the entity uses the correct ID before updating
        PqrsdMensajeEntity updated = mensajeService.update(entity);
        return ResponseEntity.ok(updated);
    }

    /**
     * Deletes a PQRSd message by ID.
     *
     * @param id the unique identifier of the message to delete.
     * @return HTTP 204 if successfully deleted, or HTTP 404 if not found.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        PqrsdMensajeEntity existing = mensajeService.findById(id);
        if (existing == null) {
            return ResponseEntity.notFound().build(); // 404 if the message does not exist
        }
        mensajeService.deleteById(id);
        return ResponseEntity.noContent().build(); // 204 No Content response
    }
}

/*
 * --- Technical Summary ---
 * The PqrsdMensajeController provides a RESTful API to manage 
 * PQRSd messages. It allows clients to:
 * - Retrieve all messages
 * - Retrieve a message by ID
 * - Create a new message
 * - Update an existing message
 * - Delete a message
 *
 * It uses HTTP status codes appropriately to indicate success (200, 201, 204) 
 * or errors (404). This controller is a key component for enabling communication 
 * and message tracking within the PQRSd workflow.
 */
