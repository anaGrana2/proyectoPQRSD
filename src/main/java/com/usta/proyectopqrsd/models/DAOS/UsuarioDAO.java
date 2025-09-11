package com.usta.proyectopqrsd.models.DAOS;

import com.usta.proyectopqrsd.entities.UsuarioEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * UsuarioDAO
 *
 * This interface acts as the Data Access Object (DAO) for {@link UsuarioEntity}.
 * It provides CRUD operations and database interaction methods for the "usuarios" table,
 * leveraging Spring Data JPA.
 *
 * Purpose:
 * - Centralizes persistence logic for user entities.
 * - Allows other layers (services, controllers) to interact with the database
 *   without writing SQL queries directly.
 *
 * Notes:
 * - By extending {@link JpaRepository}, this DAO inherits methods such as:
 *   save(), findById(), findAll(), deleteById(), etc.
 * - No custom query methods are defined here, but they can be added later if the application
 *   requires queries like "find by email" or "find by role".
 */
@Repository
public interface UsuarioDAO extends JpaRepository<UsuarioEntity, Long> {
    // Currently no custom methods defined.
    // JpaRepository provides all basic CRUD operations out of the box.
}

/*
 * ===== Technical Summary =====
 * The UsuarioDAO interface provides persistence management for user entities.
 * It extends JpaRepository, which includes ready-to-use CRUD operations.
 *
 * Key Features:
 * - Out-of-the-box methods for saving, updating, deleting, and retrieving users.
 * - Supports pagination and sorting when retrieving lists of users.
 * - Can easily be extended with custom query methods based on application needs.
 *
 * Assumptions & Limitations:
 * - Assumes the primary key of UsuarioEntity is of type Long.
 * - Provides only basic database interactions; domain-specific queries must be added explicitly.
 *
 * Use Case:
 * - Used across the application whenever user information needs to be persisted
 *   or retrieved from the database, such as in login, registration, or user management features.
 */
