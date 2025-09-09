package com.usta.proyectopqrsd.models.services;

import java.util.List;

import com.usta.proyectopqrsd.entities.PqrsdEntity;
import com.usta.proyectopqrsd.enums.EstadoPqrsd;

public interface PqrsdService {
    List<PqrsdEntity> findAll();
    
    void save(PqrsdEntity pqrsd);
    void deleteById(Long id);
    PqrsdEntity update(PqrsdEntity pqrsd);

    //CONSULTAR PQRSD
    PqrsdEntity consultarPqrsd(String radicado, String identificacion, boolean esAnonimo);
    PqrsdEntity findById(Long id);
    void actualizarEstado(PqrsdEntity pqrsd, EstadoPqrsd nuevoEstado, Long idFuncionario, String comentario);
}