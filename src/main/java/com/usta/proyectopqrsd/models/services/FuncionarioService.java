package com.usta.proyectopqrsd.models.services;

import java.util.List;

import org.springframework.web.multipart.MultipartFile;

import com.usta.proyectopqrsd.entities.FuncionarioEntity;
import com.usta.proyectopqrsd.enums.RolFuncionario;

/**
 * Service interface for managing Funcionario (staff/employee) entities.
 * 
 * This interface defines methods for CRUD operations, role-based retrieval,
 * account creation, file uploads, and email notifications related to funcionarios.
 * 
 * Notes:
 * - Some methods are intended for SUPER ADMIN operations (role-specific management).
 * - Certain methods handle security-sensitive operations such as password generation and hashing.
 * - MultipartFile operations are used for uploading profile images or documents.
 */
public interface FuncionarioService {

    /**
     * Retrieve all funcionarios.
     *
     * @return a List of {@link FuncionarioEntity}.
     */
    List<FuncionarioEntity> findAll();

    /**
     * Find a funcionario by their ID.
     *
     * @param id the unique identifier of the funcionario.
     * @return the {@link FuncionarioEntity} if found, otherwise null.
     */
    FuncionarioEntity findById(Long id);

    /**
     * Save a new funcionario to the database.
     *
     * @param funcionario the {@link FuncionarioEntity} to save.
     */
    void save(FuncionarioEntity funcionario);

    /**
     * Delete a funcionario by ID.
     *
     * @param id the unique identifier of the funcionario to delete.
     */
    void deleteById(Long id);

    /**
     * Update an existing funcionario.
     *
     * @param funcionario the {@link FuncionarioEntity} with updated information.
     * @return the updated {@link FuncionarioEntity}.
     */
    FuncionarioEntity update(FuncionarioEntity funcionario);

    //------------------------SUPER ADMIN---------------------------------

    /**
     * Retrieve funcionarios by their role.
     *
     * @param rol the {@link RolFuncionario} to filter funcionarios.
     * @return a List of {@link FuncionarioEntity} with the specified role.
     */
    List<FuncionarioEntity> obtenerFuncionariosPorRol(RolFuncionario rol);

    /**
     * Create a new funcionario:
     * - Generates a temporary password
     * - Hashes the password
     * - Saves the funcionario to the database
     * - Sends a welcome email with access credentials
     *
     * @param funcionario the {@link FuncionarioEntity} to create.
     * @return the created {@link FuncionarioEntity}.
     */
    FuncionarioEntity crearFuncionario(FuncionarioEntity funcionario);

    /**
     * List all funcionarios.
     *
     * @return a List of {@link FuncionarioEntity}.
     */
    List<FuncionarioEntity> listarFuncionarios();

    /**
     * Upload an image file to ImgBB (or similar service).
     *
     * @param file the {@link MultipartFile} containing the image.
     * @return a String representing the URL or identifier of the uploaded image.
     */
    String subirImagenAImgBB(MultipartFile file);

    /**
     * Delete a funcionario by ID (alternative method to deleteById).
     *
     * @param id the unique identifier of the funcionario to delete.
     */
    void delete(Long id);

    /**
     * Update a funcionario by ID with new information.
     *
     * @param id the unique identifier of the funcionario to update.
     * @param funcionarioActualizado the {@link FuncionarioEntity} with updated fields.
     * @return the updated {@link FuncionarioEntity}.
     */
    FuncionarioEntity actualizarFuncionario(Long id, FuncionarioEntity funcionarioActualizado);

    /**
     * Check if a funcionario exists by their email.
     *
     * @param correo the email to check.
     * @return true if a funcionario with the given email exists, false otherwise.
     */
    public boolean existsByCorreo(String correo);
}
