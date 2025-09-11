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

import com.usta.proyectopqrsd.entities.FuncionarioEntity;
import com.usta.proyectopqrsd.models.services.FuncionarioService;

/**
 * REST Controller for managing "Funcionario" (Employee/Staff) resources.
 *
 * This controller provides CRUD endpoints to handle employee-related data
 * in the system. It acts as the entry point for client requests, delegating
 * the actual business logic and persistence operations to {@link FuncionarioService}.
 *
 * Notes:
 * - Each endpoint returns proper HTTP status codes for success or failure.
 * - Basic error handling is included (returns 404 when an entity is not found).
 */
@RestController
@RequestMapping("/api/funcionarios")
public class FuncionarioControllerAna {

    @Autowired
    private FuncionarioService funcionarioService; // Service dependency for managing employees

    /**
     * Retrieves all employees (Funcionarios) from the system.
     *
     * @return a list of all {@link FuncionarioEntity} objects.
     */
    @GetMapping
    public List<FuncionarioEntity> findAll() {
        return funcionarioService.findAll();
    }

    /**
     * Retrieves a specific employee by ID.
     *
     * @param id the unique identifier of the employee.
     * @return HTTP 200 with the employee entity if found, or HTTP 404 if not found.
     */
    @GetMapping("/{id}")
    public ResponseEntity<FuncionarioEntity> findById(@PathVariable Long id) {
        FuncionarioEntity entity = funcionarioService.findById(id);
        if (entity == null) {
            return ResponseEntity.notFound().build(); // Return 404 if employee does not exist
        }
        return ResponseEntity.ok(entity); // Return 200 with employee data
    }

    /**
     * Creates a new employee.
     *
     * @param entity the employee entity provided in the request body.
     * @return HTTP 201 with the created entity.
     */
    @PostMapping
    public ResponseEntity<FuncionarioEntity> create(@RequestBody FuncionarioEntity entity) {
        funcionarioService.save(entity);
        return ResponseEntity.status(HttpStatus.CREATED).body(entity);
    }

    /**
     * Updates an existing employee by ID.
     *
     * @param id the unique identifier of the employee to update.
     * @param entity the updated employee entity provided in the request body.
     * @return HTTP 200 with the updated entity if successful, or HTTP 404 if not found.
     */
    @PutMapping("/{id}")
    public ResponseEntity<FuncionarioEntity> update(@PathVariable Long id, @RequestBody FuncionarioEntity entity) {
        FuncionarioEntity existing = funcionarioService.findById(id);
        if (existing == null) {
            return ResponseEntity.notFound().build(); // Return 404 if employee does not exist
        }
        entity.setIdFuncionario(id); // Ensure the ID matches the path variable
        FuncionarioEntity updated = funcionarioService.update(entity);
        return ResponseEntity.ok(updated);
    }

    /**
     * Deletes an employee by ID.
     *
     * @param id the unique identifier of the employee to delete.
     * @return HTTP 204 if deletion was successful, or HTTP 404 if employee not found.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        FuncionarioEntity existing = funcionarioService.findById(id);
        if (existing == null) {
            return ResponseEntity.notFound().build(); // Return 404 if employee does not exist
        }
        funcionarioService.deleteById(id);
        return ResponseEntity.noContent().build(); // Return 204 (No Content) if successful
    }
}

/*
 * --- Technical Summary ---
 * The FuncionarioController exposes a RESTful API for managing employees (Funcionarios).
 * It allows clients to:
 * - Retrieve all employees
 * - Retrieve a specific employee by ID
 * - Create a new employee
 * - Update an existing employee
 * - Delete an employee by ID
 *
 * The controller ensures proper use of HTTP status codes (200, 201, 204, 404) and
 * delegates all persistence and business logic to FuncionarioService, keeping
 * controller responsibilities focused on request handling.
 */
