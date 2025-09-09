package com.usta.proyectopqrsd.models.services;

import com.usta.proyectopqrsd.entities.EncuestaEntity;

import java.util.List;

public interface EncuestaService {
    List<EncuestaEntity> findAll();
    EncuestaEntity findById(Long id);
    void save(EncuestaEntity encuesta);
    void deleteById(Long id);
    EncuestaEntity update(EncuestaEntity encuesta);
}