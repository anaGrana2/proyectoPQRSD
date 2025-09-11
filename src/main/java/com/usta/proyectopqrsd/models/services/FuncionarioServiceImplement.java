package com.usta.proyectopqrsd.models.services;

import java.util.Base64;
import java.util.List;
import java.util.Map;
import java.util.Random;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.multipart.MultipartFile;

import com.usta.proyectopqrsd.entities.FuncionarioEntity;
import com.usta.proyectopqrsd.enums.RolFuncionario;
import com.usta.proyectopqrsd.models.DAOS.FuncionarioDAO;

/**
 * Implementation of the {@link FuncionarioService} interface.
 * 
 * This service provides business logic for managing funcionario (staff/employee) entities.
 * Responsibilities include:
 * - CRUD operations
 * - Role-based queries
 * - Account creation with temporary password generation
 * - Email notifications
 * - Profile image uploads to external service (ImgBB)
 */
@Service
public class FuncionarioServiceImplement implements FuncionarioService {

    @Autowired
    private FuncionarioDAO funcionarioDao;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private EmailService emailService;

    @Value("${imgbb.api.key}")
    private String IMGBB_API_KEY; // API key for image hosting service

    @Override
    @Transactional(readOnly = true)
    public List<FuncionarioEntity> findAll() {
        // Retrieve all funcionarios from database
        return funcionarioDao.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public FuncionarioEntity findById(Long id) {
        // Retrieve a funcionario by ID; returns null if not found
        return funcionarioDao.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public void save(FuncionarioEntity funcionario) {
        // Save a new funcionario to the database
        funcionarioDao.save(funcionario);
    }

    @Override
    @Transactional
    public void deleteById(Long id) {
        // Delete a funcionario by ID
        funcionarioDao.deleteById(id);
    }

    @Override
    @Transactional
    public FuncionarioEntity update(FuncionarioEntity funcionario) {
        // Update an existing funcionario
        return funcionarioDao.save(funcionario);
    }

    @Override
    public List<FuncionarioEntity> obtenerFuncionariosPorRol(RolFuncionario rol) {
        // Retrieve funcionarios filtered by role
        return funcionarioDao.findByRol(rol);
    }

    @Override
    public FuncionarioEntity crearFuncionario(FuncionarioEntity funcionario) {
        // Create a new funcionario with temporary password and send welcome email

        // 1. Generate temporary password
        String contrasenaTemporal = generarContrasenaTemporal();

        // 2. Hash the password
        String hashedPassword = passwordEncoder.encode(contrasenaTemporal);
        funcionario.setPassword(hashedPassword);

        // 3. Save funcionario in database
        FuncionarioEntity nuevo = funcionarioDao.save(funcionario);

        // 4. Send welcome email with temporary password
        String linkLogin = "http://localhost:8080/login"; // Replace with production domain if needed
        emailService.enviarCorreoBienvenida(
                funcionario.getCorreo(),
                funcionario.getCorreo(),
                contrasenaTemporal,
                linkLogin
        );

        return nuevo;
    }

    /**
     * Generates a random temporary password.
     *
     * @return a 10-character password containing letters, digits, and special characters
     */
    private String generarContrasenaTemporal() {
        int longitud = 10;
        String caracteres = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789@#$%";
        StringBuilder sb = new StringBuilder();
        Random random = new Random();
        for (int i = 0; i < longitud; i++) {
            int index = random.nextInt(caracteres.length());
            sb.append(caracteres.charAt(index));
        }
        return sb.toString();
    }

    @Override
    public List<FuncionarioEntity> listarFuncionarios() {
        // List all funcionarios (duplicate of findAll)
        return funcionarioDao.findAll();
    }

    @Override
    public String subirImagenAImgBB(MultipartFile file) {
        // Upload profile image to ImgBB and return its public URL
        try {
            String url = "https://api.imgbb.com/1/upload?key=" + IMGBB_API_KEY;
            String base64 = Base64.getEncoder().encodeToString(file.getBytes());

            MultiValueMap<String, String> body = new LinkedMultiValueMap<>();
            body.add("image", base64);

            RestTemplate restTemplate = new RestTemplate();
            Map response = restTemplate.postForObject(url, body, Map.class);

            Map data = (Map) response.get("data");
            return (String) data.get("display_url");

        } catch (Exception e) {
            throw new RuntimeException("Error uploading image to ImgBB", e);
        }
    }

    @Override
    public void delete(Long id) {
        // Delete a funcionario by ID (alternative method)
        funcionarioDao.deleteById(id);
    }

    @Override
    public FuncionarioEntity actualizarFuncionario(Long id, FuncionarioEntity funcionarioActualizado) {
        // Update funcionario fields based on input, including role and profile image
        return funcionarioDao.findById(id).map(funcionarioExistente -> {
            funcionarioExistente.setNombre(funcionarioActualizado.getNombre());
            funcionarioExistente.setCorreo(funcionarioActualizado.getCorreo());
            funcionarioExistente.setDependencia(funcionarioActualizado.getDependencia());

            // Update profile photo only if provided
            if (funcionarioActualizado.getFotoPerfil() != null && !funcionarioActualizado.getFotoPerfil().isEmpty()) {
                funcionarioExistente.setFotoPerfil(funcionarioActualizado.getFotoPerfil());
            }

            // Role assignment logic
            if (funcionarioExistente.getRol() == RolFuncionario.ADMINISTRADOR) {
                funcionarioExistente.setRol(RolFuncionario.ADMINISTRADOR);
            } else {
                funcionarioExistente.setRol(RolFuncionario.FUNCIONARIO);
            }

            return funcionarioDao.save(funcionarioExistente);
        }).orElseThrow(() -> new RuntimeException("Funcionario not found with id: " + id));
    }

    @Override
    public boolean existsByCorreo(String correo) {
        // Check if a funcionario exists with the given email
        return funcionarioDao.existsByCorreo(correo);
    }
}
