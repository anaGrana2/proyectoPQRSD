package com.usta.proyectopqrsd.models.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.usta.proyectopqrsd.entities.UsuarioEntity;
import com.usta.proyectopqrsd.models.DAOS.UsuarioDAO;

/**
 * Implementation of the UsuarioService interface.
 * 
 * This service provides CRUD operations for UsuarioEntity objects
 * using the underlying UsuarioDAO for data persistence.
 * 
 * Responsibilities:
 * - Retrieve all users or a single user by ID.
 * - Save new users.
 * - Delete users by ID.
 * - Update existing users.
 * 
 * Notes:
 * - All operations are transactional.
 * - Read operations are marked as read-only for performance optimization.
 * - The service does not perform validation or business logic; it delegates persistence to the DAO layer.
 */
@Service
public class UsuarioServiceImplement implements UsuarioService {

    @Autowired
    private UsuarioDAO usuarioDao; // DAO responsible for user persistence

    /**
     * Retrieve all users from the system.
     * @return List of all UsuarioEntity objects
     */
    @Override
    @Transactional(readOnly = true)
    public List<UsuarioEntity> findAll() {
        return usuarioDao.findAll();
    }

    /**
     * Retrieve a user by its unique identifier.
     * @param id The unique ID of the user
     * @return UsuarioEntity if found, otherwise null
     */
    @Override
    @Transactional(readOnly = true)
    public UsuarioEntity findById(Long id) {
        return usuarioDao.findById(id).orElse(null);
    }

    /**
     * Persist a new user in the system.
     * @param usuario The user entity to save
     */
    @Override
    @Transactional
    public void save(UsuarioEntity usuario) {
        usuarioDao.save(usuario);
    }

    /**
     * Delete a user by its unique identifier.
     * @param id The unique ID of the user to delete
     */
    @Override
    @Transactional
    public void deleteById(Long id) {
        usuarioDao.deleteById(id);
    }

    /**
     * Update an existing user's information.
     * @param usuario The user entity with updated information
     * @return The updated UsuarioEntity after saving
     */
    @Override
    @Transactional
    public UsuarioEntity update(UsuarioEntity usuario) {
        return usuarioDao.save(usuario);
    }
}
