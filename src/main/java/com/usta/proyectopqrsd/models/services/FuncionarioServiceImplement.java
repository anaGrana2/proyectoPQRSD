package com.usta.proyectopqrsd.models.services;

import com.usta.proyectopqrsd.entities.FuncionarioEntity;
import com.usta.proyectopqrsd.enums.RolFuncionario;
import com.usta.proyectopqrsd.models.DAOS.FuncionarioDAO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.multipart.MultipartFile;

import java.util.Base64;
import java.util.List;
import java.util.Map;
import java.util.Random;

@Service
public class FuncionarioServiceImplement implements FuncionarioService {

    @Autowired
    private FuncionarioDAO funcionarioDao;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private EmailService emailService;

    @Value("${imgbb.api.key}")
    private String IMGBB_API_KEY;

    @Override
    @Transactional(readOnly = true)
    public List<FuncionarioEntity> findAll() {
        return funcionarioDao.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public FuncionarioEntity findById(Long id) {
        return funcionarioDao.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public void save(FuncionarioEntity funcionario) {
        funcionarioDao.save(funcionario);
    }

    @Override
    @Transactional
    public void deleteById(Long id) {
        funcionarioDao.deleteById(id);
    }

    @Override
    @Transactional
    public FuncionarioEntity update(FuncionarioEntity funcionario) {
        return funcionarioDao.save(funcionario);
    }

    @Override
    public List<FuncionarioEntity> obtenerFuncionariosPorRol(RolFuncionario rol) {
        return funcionarioDao.findByRol(rol);
    }

    @Override
    public FuncionarioEntity crearFuncionario(FuncionarioEntity funcionario) {
        // 1. Generar contraseña temporal
        String contrasenaTemporal = generarContrasenaTemporal();

        // 2. Hashear contraseña
        String hashedPassword = passwordEncoder.encode(contrasenaTemporal);
        funcionario.setPassword(hashedPassword);

        // 3. Guardar funcionario en la base de datos
        FuncionarioEntity nuevo = funcionarioDao.save(funcionario);

        // 4. Enviar correo con la contraseña sin hashear
        String linkLogin = "http://localhost:8080/login"; // Cambia a tu dominio real si estás en producción
        emailService.enviarCorreoBienvenida(
                funcionario.getCorreo(),
                funcionario.getCorreo(),
                contrasenaTemporal,
                linkLogin
        );

        return nuevo;
    }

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
        return funcionarioDao.findAll();
    }

    @Override
    public String subirImagenAImgBB(MultipartFile file) {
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
            throw new RuntimeException("Error subiendo imagen a ImgBB", e);
        }
    }

    @Override
    public void delete(Long id) {
        funcionarioDao.deleteById(id);
    }

    @Override
    public FuncionarioEntity actualizarFuncionario(Long id, FuncionarioEntity funcionarioActualizado) {
    return funcionarioDao.findById(id).map(funcionarioExistente -> {
        funcionarioExistente.setNombre(funcionarioActualizado.getNombre());
        funcionarioExistente.setCorreo(funcionarioActualizado.getCorreo());
        funcionarioExistente.setDependencia(funcionarioActualizado.getDependencia());

        // Solo actualizamos la foto si viene algo nuevo
        if (funcionarioActualizado.getFotoPerfil() != null && !funcionarioActualizado.getFotoPerfil().isEmpty()) {
            funcionarioExistente.setFotoPerfil(funcionarioActualizado.getFotoPerfil());
        }

        if (funcionarioExistente.getRol() == RolFuncionario.ADMINISTRADOR) {
            funcionarioExistente.setRol(RolFuncionario.ADMINISTRADOR);
        } else {
            funcionarioExistente.setRol(RolFuncionario.FUNCIONARIO);
        }

        return funcionarioDao.save(funcionarioExistente);
    }).orElseThrow(() -> new RuntimeException("Funcionario no encontrado con id: " + id));
}

public boolean existsByCorreo(String correo) {
    return funcionarioDao.existsByCorreo(correo);
}
}