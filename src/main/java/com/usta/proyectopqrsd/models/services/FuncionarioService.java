package com.usta.proyectopqrsd.models.services;

import com.usta.proyectopqrsd.entities.FuncionarioEntity;
import com.usta.proyectopqrsd.enums.RolFuncionario;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

public interface FuncionarioService {

    List<FuncionarioEntity> findAll();
    FuncionarioEntity findById(Long id);
    void save(FuncionarioEntity funcionario);
    void deleteById(Long id);
    FuncionarioEntity update(FuncionarioEntity funcionario);

    //------------------------SUPER ADMIN---------------------------------
    List<FuncionarioEntity> obtenerFuncionariosPorRol(RolFuncionario rol);

    /**
     * Crea un funcionario nuevo:
     * - Genera una contraseña temporal
     * - Hashea la contraseña
     * - Guarda en la base de datos
     * - Envía correo con datos de acceso
     */
    FuncionarioEntity crearFuncionario(FuncionarioEntity funcionario);

    List<FuncionarioEntity> listarFuncionarios();

    String subirImagenAImgBB(MultipartFile file);

    void delete(Long id);

    FuncionarioEntity actualizarFuncionario(Long id, FuncionarioEntity funcionarioActualizado);

    public boolean existsByCorreo(String correo);
}