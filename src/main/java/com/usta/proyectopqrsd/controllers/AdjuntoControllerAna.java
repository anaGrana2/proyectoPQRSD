package com.usta.proyectopqrsd.controllers;

import java.net.URI;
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

import com.usta.proyectopqrsd.entities.AdjuntoEntity;
import com.usta.proyectopqrsd.models.services.AdjuntoService;

/**
 * REST controller for managing "Adjunto" entities (attachments).
 * 
 * Provides CRUD operations and a custom endpoint for downloading attachments.
 * Each endpoint interacts with the service layer (AdjuntoService) to access and
 * modify attachment data stored in the database or filesystem.
 */
@RestController
@RequestMapping("/api/adjuntos")
public class AdjuntoControllerAna {

    /**
     * Service layer dependency for handling business logic related to attachments.
     * Autowired by Spring for dependency injection.
     */
    @Autowired
    private AdjuntoService adjuntoService;

    /**
     * Retrieves all attachments from the system.
     *
     * @return a list of AdjuntoEntity objects representing all stored attachments.
     */
    @GetMapping
    public List<AdjuntoEntity> findAll() {
        return adjuntoService.findAll();
    }

    /**
     * Retrieves a single attachment by its unique ID.
     *
     * @param id the unique identifier of the attachment.
     * @return ResponseEntity containing the AdjuntoEntity if found,
     *         or a 404 Not Found response if the attachment does not exist.
     */
    @GetMapping("/{id}")
    public ResponseEntity<AdjuntoEntity> findById(@PathVariable Long id) {
        AdjuntoEntity adjunto = adjuntoService.findById(id);
        if (adjunto == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(adjunto);
    }

    /**
     * Creates a new attachment record.
     *
     * @param adjunto the attachment entity provided in the request body.
     * @return ResponseEntity with status 201 Created containing the saved entity.
     * 
     * Notes:
     * - Assumes the request body contains a valid AdjuntoEntity.
     * - No validation logic is explicitly handled here.
     */
    @PostMapping
    public ResponseEntity<AdjuntoEntity> create(@RequestBody AdjuntoEntity adjunto) {
        adjuntoService.save(adjunto);
        return ResponseEntity.status(HttpStatus.CREATED).body(adjunto);
    }

    /**
     * Updates an existing attachment by its ID.
     *
     * @param id the ID of the attachment to update.
     * @param adjunto the updated attachment data from the request body.
     * @return ResponseEntity with the updated entity if successful,
     *         or a 404 Not Found response if the attachment does not exist.
     */
    @PutMapping("/{id}")
    public ResponseEntity<AdjuntoEntity> update(@PathVariable Long id, @RequestBody AdjuntoEntity adjunto) {
        AdjuntoEntity existing = adjuntoService.findById(id);
        if (existing == null) {
            return ResponseEntity.notFound().build();
        }
        // Ensure the correct ID is set before updating
        adjunto.setIdAdjunto(id);
        AdjuntoEntity updated = adjuntoService.update(adjunto);
        return ResponseEntity.ok(updated);
    }

    /**
     * Deletes an attachment by its ID.
     *
     * @param id the unique identifier of the attachment to delete.
     * @return ResponseEntity with status 204 No Content if deletion is successful,
     *         or 404 Not Found if the attachment does not exist.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        AdjuntoEntity existing = adjuntoService.findById(id);
        if (existing == null) {
            return ResponseEntity.notFound().build();
        }
        adjuntoService.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    /**
     * Provides a download response for an attachment by redirecting to its file location.
     *
     * @param id the unique identifier of the attachment to download.
     * @return ResponseEntity with a redirect (302 Found) to the file URI,
     *         including a Content-Disposition header to force download.
     * 
     * Notes:
     * - This method assumes the attachment entity contains a valid "rutaArchivo" (file path/URL).
     * - The response triggers a download dialog in the client browser.
     * - If the attachment is not found, a 404 Not Found is returned.
     */
    @GetMapping("/download/{id}")
    public ResponseEntity<Void> descargarAdjunto(@PathVariable Long id) {
        AdjuntoEntity entity = adjuntoService.findById(id);
        if (entity == null) {
            return ResponseEntity.notFound().build();
        }

        // Redirect to the file URI while forcing the browser to download it
        return ResponseEntity.status(HttpStatus.FOUND)
                .header("Content-Disposition", "attachment; filename=\"" + entity.getNombre() + "\"")
                .location(URI.create(entity.getRutaArchivo()))
                .build();
    }
}

/**
 * Summary:
 * This file defines the AdjuntoController, a Spring REST controller for managing
 * attachments (AdjuntoEntity). It provides endpoints for creating, reading, updating,
 * deleting, and downloading attachments. It uses AdjuntoService to handle business logic
 * and ensures proper HTTP responses such as 201 Created, 404 Not Found, and 204 No Content.
 */
