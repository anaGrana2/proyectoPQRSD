package com.usta.proyectopqrsd.models.DAOS;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.usta.proyectopqrsd.entities.FuncionarioEntity;
import com.usta.proyectopqrsd.enums.RolFuncionario;

/**
 * FuncionarioDAO
 *
 * This interface is a Data Access Object (DAO) that provides database operations
 * for the {@link FuncionarioEntity} using Spring Data JPA.
 *
 * Purpose:
 * - Encapsulates persistence logic for the "funcionarios" table.
 * - Provides both inherited CRUD operations (from JpaRepository) and custom queries.
 *
 * Notes:
 * - Extends JpaRepository, which automatically provides common CRUD methods
 *   (e.g., save, findById, findAll, delete).
 * - Declares additional query methods based on naming conventions supported by Spring Data JPA.
 */
@Repository
public interface FuncionarioDAO extends JpaRepository<FuncionarioEntity, Long> {
      
    //--------------------- SUPER ADMIN QUERIES ------------------------------------------------
      
    /**
     * Finds all funcionarios (employees) by their assigned role.
     *
     * @param rol the role of the funcionario (e.g., ADMINISTRADOR, FUNCIONARIO, SUPER_ADMIN).
     * @return a list of funcionarios matching the specified role.
     */
    List<FuncionarioEntity> findByRol(RolFuncionario rol);
    
    /**
     * Deletes a funcionario by its unique identifier.
     *
     * @param id the primary key of the funcionario to be deleted.
     *
     * Note: This method is redundant since JpaRepository already provides
     *       {@code deleteById}, but it is explicitly declared here for clarity or customization.
     */
    void deleteById(Long id);

    /**
     * Checks if a funcionario exists with the given email address.
     *
     * @param correo the unique email to check.
     * @return true if a funcionario with the provided email exists, false otherwise.
     */
    boolean existsByCorreo(String correo);
}

/*
 * ===== Technical Summary =====
 * The FuncionarioDAO interface defines persistence operations for the FuncionarioEntity.
 *
 * Key Points:
 * - Provides standard CRUD methods via JpaRepository.
 * - Adds custom queries: 
 *   -> findByRol() for retrieving funcionarios by role.
 *   -> existsByCorreo() for checking unique email constraints.
 * - deleteById() is explicitly declared but already inherited.
 *
 * Limitations:
 * - Queries are based on Spring Data JPA naming conventions and may not cover 
 *   complex filtering without custom JPQL or @Query annotations.
 * - The explicit deleteById() could cause confusion since it duplicates JpaRepository's method.
 */
