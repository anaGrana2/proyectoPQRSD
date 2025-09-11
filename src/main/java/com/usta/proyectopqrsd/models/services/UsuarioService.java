package com.usta.proyectopqrsd.models.services;

import java.util.List;

import com.usta.proyectopqrsd.entities.UsuarioEntity;

/**
 * Service interface for managing UsuarioEntity (users) in the system.
 * 
 * Responsibilities:
 * - Provide standard CRUD operations for user entities.
 * - Serve as a contract for implementing classes to handle user persistence and retrieval.
 * 
 * Assumptions:
 * - All user-related data is managed via a persistence layer (e.g., database).
 */
public interface UsuarioService {

    /**
     * Retrieve all users from the system.
     * 
     * @return List of all UsuarioEntity objects
     */
    List<UsuarioEntity> findAll();

    /**
     * Retrieve a single user by its unique identifier.
     * 
     * @param id The unique ID of the user
     * @return UsuarioEntity if found, otherwise null
     */
    UsuarioEntity findById(Long id);

    /**
     * Persist a new user into the system.
     * 
     * @param usuario The user entity to save
     */
    void save(UsuarioEntity usuario);

    /**
     * Delete a user by its unique identifier.
     * 
     * @param id The unique ID of the user to delete
     */
    void deleteById(Long id);

    /**
     * Update an existing user's information.
     * 
     * @param usuario The user entity with updated data
     * @return The updated UsuarioEntity after saving
     */
    UsuarioEntity update(UsuarioEntity usuario);
}
