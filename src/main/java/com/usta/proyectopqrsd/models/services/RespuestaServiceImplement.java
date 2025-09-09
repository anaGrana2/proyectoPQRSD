package com.usta.proyectopqrsd.models.services;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import com.usta.proyectopqrsd.entities.AdjuntoRespuestaEntity;
import com.usta.proyectopqrsd.entities.FuncionarioEntity;
import com.usta.proyectopqrsd.entities.PqrsdEntity;
import com.usta.proyectopqrsd.entities.RespuestaEntity;
import com.usta.proyectopqrsd.models.DAOS.RespuestaDAO;

@Service
public class RespuestaServiceImplement implements RespuestaService {

    private final RespuestaDAO respuestaDao;
    private final FuncionarioService funcionarioService;
    private final CloudinaryService cloudinaryService;

    public RespuestaServiceImplement(RespuestaDAO respuestaDao,
                                    FuncionarioService funcionarioService,
                                    CloudinaryService cloudinaryService) {
        this.respuestaDao = respuestaDao;
        this.funcionarioService = funcionarioService;
        this.cloudinaryService = cloudinaryService;
    }

    @Override
    @Transactional(readOnly = true)
    public List<RespuestaEntity> findAll() {
        return respuestaDao.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public RespuestaEntity findById(Long id) {
        return respuestaDao.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public void save(RespuestaEntity respuesta) {
        respuestaDao.save(respuesta);
    }

    @Override
    @Transactional
    public void deleteById(Long id) {
        respuestaDao.deleteById(id);
    }

    @Override
    @Transactional
    public RespuestaEntity update(RespuestaEntity respuesta) {
        return respuestaDao.save(respuesta);
    }

    @Override
    @Transactional(readOnly = true)
    public List<RespuestaEntity> obtenerRespuestasPorPqrsd(Long idPqrsd) {
        return respuestaDao.findByPqrsd_IdPqrsdOrderByFechaRespuestaAsc(idPqrsd);
    }

    @Override
    @Transactional(readOnly = true)
    public List<RespuestaEntity> listarRespuestasPorPqrsd(PqrsdEntity pqrsd) {
        return respuestaDao.findByPqrsdOrderByFechaRespuestaAsc(pqrsd);
    }

    @Override
    @Transactional
    public RespuestaEntity registrarRespuesta(PqrsdEntity pqrsd,
                                               Long idFuncionario,
                                               String texto,
                                               boolean esFinal,
                                               MultipartFile archivo) throws IOException {
        // Obtener funcionario desde service
        FuncionarioEntity funcionario = funcionarioService.findById(idFuncionario);
        if (funcionario == null) {
            throw new IllegalArgumentException("Funcionario no encontrado con ID: " + idFuncionario);
        }

        // Crear nueva respuesta
        RespuestaEntity respuesta = new RespuestaEntity();
        respuesta.setPqrsd(pqrsd);
        respuesta.setFuncionario(funcionario);
        respuesta.setTextoRespuesta(texto);
        respuesta.setEsFinal(esFinal);  // false si no se marca
        respuesta.setCantRespuesta(1L); // o lógica para contar respuestas previas
        respuesta.setFechaRespuesta(LocalDateTime.now());

        // Subir archivo si existe
        if (archivo != null && !archivo.isEmpty()) {
    String folder = "pqrsd/" + pqrsd.getIdPqrsd() + "/respuestas";
    // Generar publicId seguro automáticamente
    String publicId = folder + "/" + System.currentTimeMillis(); 
    var resultado = cloudinaryService.upload(archivo, folder, publicId, "raw");
    
    // Usar el secure_url que devuelve Cloudinary
    String urlArchivo = (String) resultado.get("secure_url");

    AdjuntoRespuestaEntity adjunto = new AdjuntoRespuestaEntity();
    adjunto.setRespuesta(respuesta);
    adjunto.setNombre(archivo.getOriginalFilename()); // nombre original para mostrar
    adjunto.setRutaArchivo(urlArchivo); // url segura
    adjunto.setTipoMime(archivo.getContentType());
    respuesta.getAdjuntos().add(adjunto);
}

        return respuestaDao.save(respuesta);
    }
}