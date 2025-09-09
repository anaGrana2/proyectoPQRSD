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
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.usta.proyectopqrsd.entities.FuncionarioEntity;
import com.usta.proyectopqrsd.enums.RolFuncionario;
import com.usta.proyectopqrsd.models.services.FuncionarioService;

@Controller
public class SuperAdminController {
    private final FuncionarioService funcionarioService;

    public SuperAdminController(FuncionarioService funcionarioService) {
        this.funcionarioService = funcionarioService;
    }

    // DASHBOARD SUPER ADMIN
    @GetMapping("/dashboardSuperAdmin")
    public String mostrarDashboard() {
        return "superAdmin/dashboardSuperAdmin";
    }

    // Vista solo de funcionarios
    @GetMapping("/gestionarFuncionarios")
    public String mostrarFuncionarios(Model model) {
        model.addAttribute("funcionarios",
            funcionarioService.obtenerFuncionariosPorRol(RolFuncionario.FUNCIONARIO));
        return "superAdmin/funcionariosTabla"; 
    }

    // Vista solo de administradores
    @GetMapping("/gestionarAdministradores")
    public String mostrarAdministradores(Model model) {
        model.addAttribute("administradores",
            funcionarioService.obtenerFuncionariosPorRol(RolFuncionario.ADMINISTRADOR));
        return "superAdmin/administradoresTabla"; 
    }

    //Crear funcionario
    // Mostrar formulario de Administrador
    @GetMapping("/registrarAdministrador")
    public String formAdmin(Model model) {
        model.addAttribute("funcionario", new FuncionarioEntity());
        return "superAdmin/registroAdmin";
    }

    // Guardar Administrador
   @PostMapping("/guardarAdmin")
@ResponseBody
public Map<String, Object> guardarAdminAjax(@ModelAttribute FuncionarioEntity funcionario, 
                                            @RequestParam(value = "file", required = false) MultipartFile file) {
    Map<String, Object> response = new HashMap<>();

    // Verificar correo
    if (funcionarioService.existsByCorreo(funcionario.getCorreo())) {
        response.put("status", "error");
        response.put("message", "El correo ya existe");
        return response;
    }

    // Validar tamaño de imagen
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

    // Asignar rol y crear funcionario
    funcionario.setRol(RolFuncionario.ADMINISTRADOR);
    funcionarioService.crearFuncionario(funcionario);

    response.put("status", "success");
    response.put("message", "Administrador registrado correctamente");
    return response;
}
    // Mostrar formulario de Funcionario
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

    // Guardar Funcionario
    @PostMapping("/guardarFuncionario")
@ResponseBody // importante para que devuelva JSON
public Map<String, Object> guardarFuncionario(@ModelAttribute FuncionarioEntity funcionario,
                                              @RequestParam(value = "file", required = false) MultipartFile file) {
    Map<String, Object> response = new HashMap<>();

    // 1️⃣ Verificar si el correo ya existe
    if (funcionarioService.existsByCorreo(funcionario.getCorreo())) {
        response.put("status", "error");
        response.put("field", "correo"); // para poder mostrarlo debajo del input si quieres
        response.put("message", "El correo ya existe");
        return response;
    }

    // 2️⃣ Validar y subir imagen si hay
    if (file != null && !file.isEmpty()) {
        if (file.getSize() > 10 * 1024 * 1024) {
            response.put("status", "error");
            response.put("message", "La imagen no puede superar los 10 MB");
            return response;
        }
        String url = funcionarioService.subirImagenAImgBB(file);
        funcionario.setFotoPerfil(url);
    } else {
        funcionario.setFotoPerfil(null); // permite guardar sin foto
    }

    // 3️⃣ Asignar rol FUNCIONARIO
    funcionario.setRol(RolFuncionario.FUNCIONARIO);

    // 4️⃣ Crear funcionario
    funcionarioService.crearFuncionario(funcionario);

    // 5️⃣ Responder con éxito
    response.put("status", "success");
    response.put("message", "Funcionario registrado correctamente");
    return response;
}
    //EliminarFuncionario
    @GetMapping("/funcionarios/eliminar/{id}") 
    public String eliminarFuncionario(@PathVariable("id") Long id) {
        funcionarioService.delete(id);
        return "redirect:/gestionarFuncionarios"; 
    }

    //EliminarAdministrador
    @GetMapping("/administradores/eliminar/{id}") 
    public String eliminarAdmininstrador(@PathVariable("id") Long id) {
        funcionarioService.delete(id);
        return "redirect:/gestionarAdministradores"; 
    }

    // ===== EDITAR ADMIN =====

// Mostrar formulario con datos cargados
@GetMapping("/administradores/editar/{id}")
public String editarAdministradorForm(@PathVariable("id") Long id, Model model) {
    FuncionarioEntity admin = funcionarioService.findById(id);
    model.addAttribute("funcionario", admin);
    return "superAdmin/editarAdmin";
}

// Guardar cambios
@PostMapping("/administradores/actualizar/{id}")
public String actualizarAdministrador(@PathVariable("id") Long id,
                                      @ModelAttribute FuncionarioEntity administrador,
                                      @RequestParam(value = "file", required = false) MultipartFile file) {

    // Depuración
    System.out.println("File recibido para admin: " + (file != null ? file.getOriginalFilename() : "null"));

    // Traer administrador de la base
    FuncionarioEntity existente = funcionarioService.findById(id);

    // Actualizar campos
    existente.setNombre(administrador.getNombre());
    existente.setCorreo(administrador.getCorreo());
    existente.setDependencia(administrador.getDependencia());

    // Actualizar foto si se subió nueva
    if (file != null && !file.isEmpty()) {
        String url = funcionarioService.subirImagenAImgBB(file);
        existente.setFotoPerfil(url);
    }

    // Forzar rol de administrador
    existente.setRol(RolFuncionario.ADMINISTRADOR);

    // Guardar cambios
    funcionarioService.save(existente);

    return "redirect:/gestionarAdministradores";
}

// ===== EDITAR FUNCIONARIO =====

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

@PostMapping("/funcionarios/actualizar/{id}") 
public String actualizarFuncionario(@PathVariable("id") Long id,
                                   @ModelAttribute FuncionarioEntity funcionario,
                                   @RequestParam(value = "file", required = false) MultipartFile file,
                                   @RequestParam(value = "quitarFoto", required = false, defaultValue = "false") boolean quitarFoto) {

    FuncionarioEntity existente = funcionarioService.findById(id);

    // Actualizar campos básicos
    existente.setNombre(funcionario.getNombre());
    existente.setCorreo(funcionario.getCorreo());
    existente.setDependencia(funcionario.getDependencia());

    // Verificar el archivo subido
    if (file != null && !file.isEmpty()) {
        String url = funcionarioService.subirImagenAImgBB(file);
        existente.setFotoPerfil(url);
    } else if (quitarFoto) {
        existente.setFotoPerfil(null); // Esto es clave
    }

    funcionarioService.save(existente);

    return "redirect:/gestionarFuncionarios";
}
}