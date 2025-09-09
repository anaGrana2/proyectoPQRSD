package com.usta.proyectopqrsd.models.services;

import java.util.List;

import org.springframework.web.multipart.MultipartFile;

import com.usta.proyectopqrsd.entities.PqrsdEntity;
import com.usta.proyectopqrsd.entities.RespuestaEntity;

public interface RespuestaService {
    List<RespuestaEntity> findAll();
    RespuestaEntity findById(Long id);
    void save(RespuestaEntity respuesta);
    void deleteById(Long id);
    RespuestaEntity update(RespuestaEntity respuesta);

    //------------
    List<RespuestaEntity> obtenerRespuestasPorPqrsd(Long idPqrsd);

    List<RespuestaEntity> listarRespuestasPorPqrsd(PqrsdEntity pqrsd);
    RespuestaEntity registrarRespuesta(PqrsdEntity pqrsd, Long idFuncionario, String texto, boolean esFinal, MultipartFile archivo) throws Exception;
}