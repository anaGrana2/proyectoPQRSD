package com.usta.proyectopqrsd.controllers;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.multipart.MultipartFile;

import com.usta.proyectopqrsd.entities.FuncionarioEntity;
import com.usta.proyectopqrsd.enums.RolFuncionario;
import com.usta.proyectopqrsd.models.services.FuncionarioService;

/**
 * Controller for managing "Funcionario" (employees/officials) and "Administrador" (administrators)
 * from the perspective of a "SuperAdmin".
 *
 * Responsibilities:
 * - Displaying dashboards and management views.
 * - Handling CRUD operations for both administrators and employees.
 * - Processing image uploads and ensuring constraints such as maximum file size.
 * - Enforcing roles (FUNCIONARIO vs ADMINISTRADOR) when creating or updating entities.
 *
 * Assumptions:
 * - A FuncionarioEntity can represent both administrators and employees.
 * - Images are stored externally (ImgBB) and referenced via URLs.
 * - Basic validation is included (unique email, image size limit).
 */
@Controller
public class SuperAdminController {

    // Service layer for managing FuncionarioEntity objects
    private final FuncionarioService funcionarioService;

    public SuperAdminController(FuncionarioService funcionarioService) {
        this.funcionarioService = funcionarioService;
    }

    // ===== DASHBOARD =====

    /**
     * Display the SuperAdmin dashboard.
     *
     * @return The view name for the dashboard page.
     */
    @GetMapping("/dashboardSuperAdmin")
    public String mostrarDashboard() {
        return "superAdmin/dashboardSuperAdmin";
    }

    // ===== LIST VIEWS =====

    /**
     * Display only employees (FUNCIONARIO role).
     *
     * @param model Spring Model to pass attributes to the view.
     * @return The view name for the employees table.
     */
    @GetMapping("/gestionarFuncionarios")
    public String mostrarFuncionarios(Model model) {
        model.addAttribute("funcionarios",
            funcionarioService.obtenerFuncionariosPorRol(RolFuncionario.FUNCIONARIO));
        return "superAdmin/funcionariosTabla"; 
    }

    /**
     * Display only administrators (ADMINISTRADOR role).
     *
     * @param model Spring Model to pass attributes to the view.
     * @return The view name for the administrators table.
     */
    @GetMapping("/gestionarAdministradores")
    public String mostrarAdministradores(Model model) {
        model.addAttribute("administradores",
            funcionarioService.obtenerFuncionariosPorRol(RolFuncionario.ADMINISTRADOR));
        return "superAdmin/administradoresTabla"; 
    }

    // ===== CREATE ADMIN =====

    /**
     * Display form for registering a new administrator.
     *
     * @param model Spring Model to hold form attributes.
     * @return The view name for the admin registration form.
     */
    @GetMapping("/registrarAdministrador")
    public String formAdmin(Model model) {
        model.addAttribute("funcionario", new FuncionarioEntity());
        return "superAdmin/registroAdmin";
    }

    /**
     * Save a new administrator.
     * Validates email uniqueness, processes optional profile image, and assigns ADMINISTRADOR role.
     *
     * @param funcionario The FuncionarioEntity to be saved.
     * @param file Optional profile picture (max 10 MB).
     * @return JSON response with status and message.
     */
    @PostMapping("/guardarAdmin")
    @ResponseBody
    public Map<String, Object> guardarAdminAjax(@ModelAttribute FuncionarioEntity funcionario, 
                                                @RequestParam(value = "file", required = false) MultipartFile file) {
        Map<String, Object> response = new HashMap<>();

        // Validate email uniqueness
        if (funcionarioService.existsByCorreo(funcionario.getCorreo())) {
            response.put("status", "error");
            response.put("message", "El correo ya existe");
            return response;
        }

        // Validate and upload profile image
        if (file != null && !file.isEmpty()) {
            if (file.getSize() > 10 * 1024 * 1024) { // Max 10 MB
                response.put("status", "error");
                response.put("message", "La imagen no puede superar los 10 MB");
                return response;
            }
            String url = funcionarioService.subirImagenAImgBB(file);
            funcionario.setFotoPerfil(url);
        } else {
            funcionario.setFotoPerfil(null);
        }

        // Assign ADMIN role
        funcionario.setRol(RolFuncionario.ADMINISTRADOR);
        funcionarioService.crearFuncionario(funcionario);

        response.put("status", "success");
        response.put("message", "Administrador registrado correctamente");
        return response;
    }

    // ===== CREATE FUNCIONARIO =====

    /**
     * Display form for registering a new employee (FUNCIONARIO role).
     * Also populates a list of predefined "dependencias" (departments).
     *
     * @param model Spring Model to hold form data.
     * @return The view name for the employee registration form.
     */
    @GetMapping("/registrarFuncionario")
    public String formFuncionario(Model model) {
        model.addAttribute("funcionario", new FuncionarioEntity());
        model.addAttribute("dependencias", List.of(
                "Despacho alcalde",
                "Secretario de planeación obras publicas",
                "Secretario de gobierno",
                "Secretario de hacienda",
                "Secretario de cultura y deporte"
        ));
        return "superAdmin/registroFuncionario";
    }

    /**
     * Save a new employee (FUNCIONARIO role).
     * Validates email uniqueness, handles optional profile picture, and persists the entity.
     *
     * @param funcionario The FuncionarioEntity to be saved.
     * @param file Optional profile picture (max 10 MB).
     * @return JSON response with status and message.
     */
    @PostMapping("/guardarFuncionario")
    @ResponseBody
    public Map<String, Object> guardarFuncionario(@ModelAttribute FuncionarioEntity funcionario,
                                                  @RequestParam(value = "file", required = false) MultipartFile file) {
        Map<String, Object> response = new HashMap<>();

        // Check if email already exists
        if (funcionarioService.existsByCorreo(funcionario.getCorreo())) {
            response.put("status", "error");
            response.put("field", "correo");
            response.put("message", "El correo ya existe");
            return response;
        }

        // Handle optional image upload
        if (file != null && !file.isEmpty()) {
            if (file.getSize() > 10 * 1024 * 1024) {
                response.put("status", "error");
                response.put("message", "La imagen no puede superar los 10 MB");
                return response;
            }
            String url = funcionarioService.subirImagenAImgBB(file);
            funcionario.setFotoPerfil(url);
        } else {
            funcionario.setFotoPerfil(null);
        }

        // Assign FUNCIONARIO role
        funcionario.setRol(RolFuncionario.FUNCIONARIO);

        // Save entity
        funcionarioService.crearFuncionario(funcionario);

        response.put("status", "success");
        response.put("message", "Funcionario registrado correctamente");
        return response;
    }

    // ===== DELETE =====

    /**
     * Delete an employee by ID.
     *
     * @param id The employee's ID.
     * @return Redirects to the employee management view.
     */
    @GetMapping("/funcionarios/eliminar/{id}") 
    public String eliminarFuncionario(@PathVariable("id") Long id) {
        funcionarioService.delete(id);
        return "redirect:/gestionarFuncionarios"; 
    }

    /**
     * Delete an administrator by ID.
     *
     * @param id The administrator's ID.
     * @return Redirects to the administrator management view.
     */
    @GetMapping("/administradores/eliminar/{id}") 
    public String eliminarAdmininstrador(@PathVariable("id") Long id) {
        funcionarioService.delete(id);
        return "redirect:/gestionarAdministradores"; 
    }

    // ===== EDIT ADMIN =====

    /**
     * Show edit form for an administrator with preloaded data.
     *
     * @param id The administrator's ID.
     * @param model Spring Model to pass attributes.
     * @return The view name for editing an administrator.
     */
    @GetMapping("/administradores/editar/{id}")
    public String editarAdministradorForm(@PathVariable("id") Long id, Model model) {
        FuncionarioEntity admin = funcionarioService.findById(id);
        model.addAttribute("funcionario", admin);
        return "superAdmin/editarAdmin";
    }

    /**
     * Update administrator data.
     *
     * @param id The administrator's ID.
     * @param administrador Updated administrator entity from the form.
     * @param file Optional new profile picture.
     * @return Redirect to administrator management view.
     */
    @PostMapping("/administradores/actualizar/{id}")
    public String actualizarAdministrador(@PathVariable("id") Long id,
                                          @ModelAttribute FuncionarioEntity administrador,
                                          @RequestParam(value = "file", required = false) MultipartFile file) {

        FuncionarioEntity existente = funcionarioService.findById(id);

        // Update fields
        existente.setNombre(administrador.getNombre());
        existente.setCorreo(administrador.getCorreo());
        existente.setDependencia(administrador.getDependencia());

        // Update photo if new file uploaded
        if (file != null && !file.isEmpty()) {
            String url = funcionarioService.subirImagenAImgBB(file);
            existente.setFotoPerfil(url);
        }

        // Ensure role is ADMIN
        existente.setRol(RolFuncionario.ADMINISTRADOR);

        // Save changes
        funcionarioService.save(existente);

        return "redirect:/gestionarAdministradores";
    }

    // ===== EDIT FUNCIONARIO =====

    /**
     * Show edit form for an employee with preloaded data.
     * Includes predefined list of dependencies (departments).
     *
     * @param id The employee's ID.
     * @param model Spring Model to hold attributes.
     * @return The view name for editing an employee.
     */
    @GetMapping("/funcionarios/editar/{id}")
    public String editarFuncionarioForm(@PathVariable("id") Long id, Model model) {
        FuncionarioEntity func = funcionarioService.findById(id);
        model.addAttribute("funcionario", func);
        model.addAttribute("dependencias", List.of(
                "Despacho alcalde",
                "Secretario de planeación obras publicas",
                "Secretario de gobierno",
                "Secretario de hacienda",
                "Secretario de cultura y deporte"
        ));
        return "superAdmin/editarFuncionario";
    }

    /**
     * Update employee data.
     * Handles optional new profile picture or removal of existing one.
     *
     * @param id The employee's ID.
     * @param funcionario Updated employee entity from the form.
     * @param file Optional new profile picture.
     * @param quitarFoto Boolean flag to explicitly remove existing profile photo.
     * @return Redirect to employee management view.
     */
    @PostMapping("/funcionarios/actualizar/{id}") 
    public String actualizarFuncionario(@PathVariable("id") Long id,
                                       @ModelAttribute FuncionarioEntity funcionario,
                                       @RequestParam(value = "file", required = false) MultipartFile file,
                                       @RequestParam(value = "quitarFoto", required = false, defaultValue = "false") boolean quitarFoto) {

        FuncionarioEntity existente = funcionarioService.findById(id);

        // Update basic fields
        existente.setNombre(funcionario.getNombre());
        existente.setCorreo(funcionario.getCorreo());
        existente.setDependencia(funcionario.getDependencia());

        // Handle profile photo update or removal
        if (file != null && !file.isEmpty()) {
            String url = funcionarioService.subirImagenAImgBB(file);
            existente.setFotoPerfil(url);
        } else if (quitarFoto) {
            existente.setFotoPerfil(null);
        }

        funcionarioService.save(existente);

        return "redirect:/gestionarFuncionarios";
    }
}

/**
 * Summary:
 * The SuperAdminController handles all views and operations related to administrators and employees.
 * It provides CRUD operations, form rendering, role assignment, and image upload management.
 * Administrators and employees share the same entity (FuncionarioEntity) but are differentiated by role.
 * The controller ensures email uniqueness, enforces role consistency, and supports both JSON (for AJAX) and view rendering.
 */
