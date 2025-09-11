package com.usta.proyectopqrsd.models.services;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import com.usta.proyectopqrsd.entities.AdjuntoRespuestaEntity;
import com.usta.proyectopqrsd.entities.FuncionarioEntity;
import com.usta.proyectopqrsd.entities.PqrsdEntity;
import com.usta.proyectopqrsd.entities.RespuestaEntity;
import com.usta.proyectopqrsd.models.DAOS.RespuestaDAO;

/**
 * Implementation of RespuestaService for managing responses related to PQRSD requests.
 * 
 * Responsibilities:
 * - CRUD operations for RespuestaEntity.
 * - Registering new responses with optional file attachments.
 * - Sending notification emails to citizens upon response creation.
 * 
 * Assumptions:
 * - CloudinaryStorageServiceImplement handles file uploads.
 * - EmailService handles email notifications.
 * - FuncionarioService provides valid employee information.
 */
@Service
public class RespuestaServiceImplement implements RespuestaService {

    private static final Logger log = LoggerFactory.getLogger(RespuestaServiceImplement.class);

    private final RespuestaDAO respuestaDao;
    private final FuncionarioService funcionarioService;
    private final CloudinaryStorageServiceImplement cloudinaryStorageService;
    private final EmailService emailService;

    @Value("${app.url:http://localhost:8081}")
    private String appUrl; // Base URL for constructing frontend links

    /**
     * Constructor injection for dependencies.
     */
    public RespuestaServiceImplement(RespuestaDAO respuestaDao,
                                     FuncionarioService funcionarioService,
                                     CloudinaryStorageServiceImplement cloudinaryService,
                                     EmailService emailService) {
        this.respuestaDao = respuestaDao;
        this.funcionarioService = funcionarioService;
        this.cloudinaryStorageService = cloudinaryService;
        this.emailService = emailService;
    }

    // ---------------- Basic CRUD Operations ----------------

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

    // ---------------- PQRSD-specific Retrieval ----------------

    /**
     * Retrieve all responses for a given PQRSD by its ID, ordered by creation date.
     */
    @Override
    @Transactional(readOnly = true)
    public List<RespuestaEntity> obtenerRespuestasPorPqrsd(Long idPqrsd) {
        return respuestaDao.findByPqrsd_IdPqrsdOrderByFechaRespuestaAsc(idPqrsd);
    }

    /**
     * List responses for a specific PQRSD entity, ordered by creation date.
     */
    @Override
    @Transactional(readOnly = true)
    public List<RespuestaEntity> listarRespuestasPorPqrsd(PqrsdEntity pqrsd) {
        return respuestaDao.findByPqrsdOrderByFechaRespuestaAsc(pqrsd);
    }

    // ---------------- Response Registration ----------------

    /**
     * Registers a new response for a PQRSD request.
     * Optionally attaches a file and sends email notifications.
     * 
     * @param pqrsd The PQRSD entity to which the response belongs
     * @param idFuncionario The employee ID creating the response
     * @param texto Text content of the response
     * @param esFinal Flag indicating whether the response is final
     * @param archivo Optional file attachment (MultipartFile)
     * @return The saved RespuestaEntity
     * @throws IOException if file upload fails
     * @throws IllegalArgumentException if employee not found
     */
    @Override
    @Transactional
    public RespuestaEntity registrarRespuesta(PqrsdEntity pqrsd,
                                              Long idFuncionario,
                                              String texto,
                                              boolean esFinal,
                                              MultipartFile archivo) throws IOException {
        // Retrieve employee creating the response
        FuncionarioEntity funcionario = funcionarioService.findById(idFuncionario);
        if (funcionario == null) {
            throw new IllegalArgumentException("Funcionario no encontrado con ID: " + idFuncionario);
        }

        // Create the response entity
        RespuestaEntity respuesta = new RespuestaEntity();
        respuesta.setPqrsd(pqrsd);
        respuesta.setFuncionario(funcionario);
        respuesta.setTextoRespuesta(texto);
        respuesta.setEsFinal(esFinal);
        respuesta.setCantRespuesta(1L);
        respuesta.setFechaRespuesta(LocalDateTime.now());

        // Handle optional file attachment
        if (archivo != null && !archivo.isEmpty()) {
            String urlArchivo = cloudinaryStorageService.storeFile(archivo);

            AdjuntoRespuestaEntity adjunto = new AdjuntoRespuestaEntity();
            adjunto.setRespuesta(respuesta);
            adjunto.setNombre(archivo.getOriginalFilename());
            adjunto.setRutaArchivo(urlArchivo);
            adjunto.setTipoMime(archivo.getContentType());

            respuesta.getAdjuntos().add(adjunto);
        }

        // Save the response to the database
        RespuestaEntity saved = respuestaDao.save(respuesta);

        // Send notification email to citizen, if email exists
        try {
            if (pqrsd != null && pqrsd.getUsuario() != null && pqrsd.getUsuario().getCorreo() != null
                    && !pqrsd.getUsuario().getCorreo().isBlank()) {

                String correoDestino = pqrsd.getUsuario().getCorreo();
                String nombreUsuario = pqrsd.getUsuario().getNombre();
                String linkDetalle = appUrl + "/consultarPqrsd";

                emailService.enviarNotificacionRespuesta(correoDestino, nombreUsuario, pqrsd.getRadicado(), linkDetalle);
            } else {
                log.info("Notification email not sent: user/email unavailable for PQRSD id={} radicado={}",
                        (pqrsd != null ? pqrsd.getIdPqrsd() : "n/a"), (pqrsd != null ? pqrsd.getRadicado() : "n/a"));
            }
        } catch (Exception e) {
            // Do not rollback response creation if email sending fails
            log.warn("Error sending notification email for PQRSD id={} : {}", pqrsd != null ? pqrsd.getIdPqrsd() : "n/a", e.getMessage());
        }

        return saved;
    }
}
