package com.usta.proyectopqrsd.controllers; 

import com.usta.proyectopqrsd.entities.UsuarioEntity;
import com.usta.proyectopqrsd.models.services.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * UsuarioController
 *
 * This class is a REST controller that exposes CRUD operations
 * for managing users (UsuarioEntity) through HTTP endpoints.
 *
 * Base path: /api/usuarios
 *
 * Notes:
 * - Uses UsuarioService to handle business logic and persistence.
 * - All endpoints return HTTP responses with appropriate status codes.
 * - Designed to handle common REST operations: GET, POST, PUT, DELETE.
 */
@RestController
@RequestMapping("/api/usuarios")
public class UsuarioController {

    /** Service layer dependency to handle business logic for users */
    @Autowired
    private UsuarioService usuarioService;

    /**
     * GET /api/usuarios
     * Retrieves a list of all users in the system.
     *
     * @return List<UsuarioEntity> - a collection of all user entities.
     */
    @GetMapping
    public List<UsuarioEntity> findAll() {
        return usuarioService.findAll();
    }

    /**
     * GET /api/usuarios/{id}
     * Retrieves a single user by its unique identifier.
     *
     * @param id - the ID of the user to retrieve.
     * @return ResponseEntity<UsuarioEntity>:
     *         - 200 OK with the user entity if found.
     *         - 404 Not Found if no user exists with the given ID.
     */
    @GetMapping("/{id}")
    public ResponseEntity<UsuarioEntity> findById(@PathVariable Long id) {
        UsuarioEntity entity = usuarioService.findById(id);
        if (entity == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(entity);
    }

    /**
     * POST /api/usuarios
     * Creates a new user in the system.
     *
     * @param entity - the user entity to create (sent in request body).
     * @return ResponseEntity<UsuarioEntity>:
     *         - 201 Created with the created user entity.
     */
    @PostMapping
    public ResponseEntity<UsuarioEntity> create(@RequestBody UsuarioEntity entity) {
        usuarioService.save(entity);
        return ResponseEntity.status(HttpStatus.CREATED).body(entity);
    }

    /**
     * PUT /api/usuarios/{id}
     * Updates an existing user with the given ID.
     *
     * @param id - the ID of the user to update.
     * @param entity - the updated user entity (sent in request body).
     * @return ResponseEntity<UsuarioEntity>:
     *         - 200 OK with the updated entity if the user exists.
     *         - 404 Not Found if no user exists with the given ID.
     *
     * Notes:
     * - The entity ID is explicitly set from the path variable to ensure consistency.
     */
    @PutMapping("/{id}")
    public ResponseEntity<UsuarioEntity> update(@PathVariable Long id, @RequestBody UsuarioEntity entity) {
        UsuarioEntity existing = usuarioService.findById(id);
        if (existing == null) {
            return ResponseEntity.notFound().build();
        }
        entity.setIdUsuario(id);
        UsuarioEntity updated = usuarioService.update(entity);
        return ResponseEntity.ok(updated);
    }

    /**
     * DELETE /api/usuarios/{id}
     * Deletes a user from the system by its ID.
     *
     * @param id - the ID of the user to delete.
     * @return ResponseEntity<Void>:
     *         - 204 No Content if the deletion was successful.
     *         - 404 Not Found if no user exists with the given ID.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        UsuarioEntity existing = usuarioService.findById(id);
        if (existing == null) {
            return ResponseEntity.notFound().build();
        }
        usuarioService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}

/**
 * === Technical Summary ===
 * The UsuarioController exposes REST endpoints for managing user entities.
 * It allows clients to:
 * - Retrieve all users (GET /api/usuarios)
 * - Retrieve a user by ID (GET /api/usuarios/{id})
 * - Create a new user (POST /api/usuarios)
 * - Update an existing user (PUT /api/usuarios/{id})
 * - Delete a user (DELETE /api/usuarios/{id})
 *
 * All operations rely on UsuarioService to handle persistence and business logic,
 * returning standard HTTP status codes for success or error handling.
 */
