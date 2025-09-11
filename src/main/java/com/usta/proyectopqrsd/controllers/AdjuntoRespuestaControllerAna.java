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

import com.usta.proyectopqrsd.entities.AdjuntoRespuestaEntity;
import com.usta.proyectopqrsd.models.services.AdjuntoRespuestaService;

/**
 * REST controller for managing "AdjuntoRespuesta" entities (attachments linked to responses).
 * 
 * Provides CRUD operations and a custom download endpoint.
 * Delegates business logic to AdjuntoRespuestaService.
 */
@RestController
@RequestMapping("/api/adjuntos-respuesta")
public class AdjuntoRespuestaControllerAna {

    /**
     * Service layer dependency for handling logic related to response attachments.
     * Automatically injected by Spring.
     */
    @Autowired
    private AdjuntoRespuestaService adjuntoRespuestaService;

    /**
     * Retrieves all response attachments.
     *
     * @return a list of AdjuntoRespuestaEntity objects representing stored response attachments.
     */
    @GetMapping
    public List<AdjuntoRespuestaEntity> findAll() {
        return adjuntoRespuestaService.findAll();
    }

    /**
     * Retrieves a single response attachment by its unique ID.
     *
     * @param id the ID of the attachment.
     * @return ResponseEntity containing the entity if found,
     *         or 404 Not Found if no record exists with the given ID.
     */
    @GetMapping("/{id}")
    public ResponseEntity<AdjuntoRespuestaEntity> findById(@PathVariable Long id) {
        AdjuntoRespuestaEntity entity = adjuntoRespuestaService.findById(id);
        if (entity == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(entity);
    }

    /**
     * Creates a new response attachment record.
     *
     * @param entity the AdjuntoRespuestaEntity object from the request body.
     * @return ResponseEntity with status 201 Created containing the created entity.
     * 
     * Notes:
     * - Assumes the entity passed in the request body is valid.
     * - No validation or error handling is explicitly implemented here.
     */
    @PostMapping
    public ResponseEntity<AdjuntoRespuestaEntity> create(@RequestBody AdjuntoRespuestaEntity entity) {
        adjuntoRespuestaService.save(entity);
        return ResponseEntity.status(HttpStatus.CREATED).body(entity);
    }

    /**
     * Updates an existing response attachment by ID.
     *
     * @param id the ID of the attachment to update.
     * @param entity the updated entity data from the request body.
     * @return ResponseEntity containing the updated entity if successful,
     *         or 404 Not Found if no record exists with the given ID.
     */
    @PutMapping("/{id}")
    public ResponseEntity<AdjuntoRespuestaEntity> update(@PathVariable Long id, @RequestBody AdjuntoRespuestaEntity entity) {
        AdjuntoRespuestaEntity existing = adjuntoRespuestaService.findById(id);
        if (existing == null) {
            return ResponseEntity.notFound().build();
        }
        // Ensure that the ID from the path is used, avoiding accidental mismatches
        entity.setIdAdjunto(id);
        AdjuntoRespuestaEntity updated = adjuntoRespuestaService.update(entity);
        return ResponseEntity.ok(updated);
    }

    /**
     * Deletes a response attachment by ID.
     *
     * @param id the ID of the attachment to delete.
     * @return ResponseEntity with status 204 No Content if deletion is successful,
     *         or 404 Not Found if no record exists with the given ID.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        AdjuntoRespuestaEntity existing = adjuntoRespuestaService.findById(id);
        if (existing == null) {
            return ResponseEntity.notFound().build();
        }
        adjuntoRespuestaService.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    /**
     * Provides a file download response for a response attachment.
     *
     * @param id the ID of the attachment to download.
     * @return ResponseEntity with a redirect (302 Found) to the file's URI,
     *         and a Content-Disposition header to force the download.
     * 
     * Notes:
     * - Assumes that the entity has a valid "rutaArchivo" property (file path/URL).
     * - Browser clients will prompt a file download with the name defined in entity.getNombre().
     * - If the entity does not exist, returns 404 Not Found.
     */
    @GetMapping("/download/{id}")
    public ResponseEntity<Void> descargarAdjunto(@PathVariable Long id) {
        AdjuntoRespuestaEntity entity = adjuntoRespuestaService.findById(id);
        if (entity == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.status(HttpStatus.FOUND)
                .header("Content-Disposition", "attachment; filename=\"" + entity.getNombre() + "\"")
                .location(URI.create(entity.getRutaArchivo()))
                .build();
    }
}

/**
 * Summary:
 * The AdjuntoRespuestaController class exposes RESTful endpoints for managing
 * response attachments (AdjuntoRespuestaEntity). It allows clients to create,
 * retrieve, update, and delete response attachments, as well as download
 * attached files. The controller delegates business logic to the service layer
 * and ensures appropriate HTTP responses (201 Created, 404 Not Found, 204 No Content).
 */
