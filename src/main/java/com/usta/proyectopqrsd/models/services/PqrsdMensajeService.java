package com.usta.proyectopqrsd.models.services;

import com.usta.proyectopqrsd.entities.PqrsdMensajeEntity;

import java.util.List;

import org.springframework.web.multipart.MultipartFile;

public interface PqrsdMensajeService {
    List<PqrsdMensajeEntity> findAll();
    PqrsdMensajeEntity findById(Long id);
    void save(PqrsdMensajeEntity mensaje);
    void deleteById(Long id);
    PqrsdMensajeEntity update(PqrsdMensajeEntity mensaje);

    //-----------------
    List<PqrsdMensajeEntity> obtenerMensajesPorPqrsd(Long idPqrsd);
    PqrsdMensajeEntity crearMensajeTexto(Long idPqrsd, Long idFuncionario, String contenido);
    PqrsdMensajeEntity crearMensajeAdjunto(Long idPqrsd, Long idFuncionario, MultipartFile file, String nombreArchivo) throws Exception;
}