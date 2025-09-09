package com.usta.proyectopqrsd.models.services;

import com.usta.proyectopqrsd.entities.UsuarioEntity;

import java.util.List;

public interface UsuarioService {
    List<UsuarioEntity> findAll();
    UsuarioEntity findById(Long id);
    void save(UsuarioEntity usuario);
    void deleteById(Long id);
    UsuarioEntity update(UsuarioEntity usuario);
}