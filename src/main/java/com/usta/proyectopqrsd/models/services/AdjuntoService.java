package com.usta.proyectopqrsd.models.services;

import com.usta.proyectopqrsd.entities.AdjuntoEntity;

import java.util.List;

public interface AdjuntoService {
    List<AdjuntoEntity> findAll();
    AdjuntoEntity findById(Long id);
    void save(AdjuntoEntity adjunto);
    void deleteById(Long id);
    AdjuntoEntity update(AdjuntoEntity adjunto);
}