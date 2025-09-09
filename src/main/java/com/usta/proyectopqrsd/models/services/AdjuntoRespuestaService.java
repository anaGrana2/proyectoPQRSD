package com.usta.proyectopqrsd.models.services;

import com.usta.proyectopqrsd.entities.AdjuntoRespuestaEntity;

import java.util.List;

public interface AdjuntoRespuestaService {
    List<AdjuntoRespuestaEntity> findAll();
    AdjuntoRespuestaEntity findById(Long id);
    void save(AdjuntoRespuestaEntity adjuntoRespuesta);
    void deleteById(Long id);
    AdjuntoRespuestaEntity update(AdjuntoRespuestaEntity adjuntoRespuesta);
}
