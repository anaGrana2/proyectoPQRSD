package com.usta.proyectopqrsd.models.services;

import java.util.List;

import com.usta.proyectopqrsd.entities.PqrsdHistorialEstadoEntity;

public interface PqrsdHistorialEstadoService {
    List<PqrsdHistorialEstadoEntity> findAll();
    PqrsdHistorialEstadoEntity findById(Long id);
    void save(PqrsdHistorialEstadoEntity historial);
    void deleteById(Long id);
    PqrsdHistorialEstadoEntity update(PqrsdHistorialEstadoEntity historial);

    //ANA
    List<PqrsdHistorialEstadoEntity> obtenerHistorialPorPqrsd(Long idPqrsd);
}