package com.usta.proyectopqrsd.models.services;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import com.usta.proyectopqrsd.entities.PqrsdEntity;
import com.usta.proyectopqrsd.entities.PqrsdMensajeEntity;
import com.usta.proyectopqrsd.enums.TipoMensaje;
import com.usta.proyectopqrsd.models.DAOS.FuncionarioDAO;
import com.usta.proyectopqrsd.models.DAOS.PqrsdMensajeDAO;

/**
 * Implementation of PqrsdMensajeService interface.
 * 
 * This service manages messages related to PQRSD requests, including
 * creation of text and attachment messages, retrieval, update, and
 * notification logic.
 */
@Service
public class PqrsdMensajeServiceImplement implements PqrsdMensajeService {

    @Autowired
    private PqrsdMensajeDAO pqrsdMensajeDao; // DAO for message persistence

    @Autowired
    private PqrsdService pqrsdService; // Service for PQRSD requests

    @Autowired
    private CloudinaryStorageServiceImplement cloudinaryStorageService; // Service for file uploads

    @Autowired
    private FuncionarioDAO funcionarioDAO; // DAO for employee entities

    @Autowired
    private EmailService emailService; // Service for sending email notifications

    @Value("${app.url:http://localhost:8081}")
    private String appUrl; // Base URL for generating links in notifications

    // ---------------- Basic CRUD Operations ----------------

    @Override
    @Transactional(readOnly = true)
    public List<PqrsdMensajeEntity> findAll() {
        return pqrsdMensajeDao.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public PqrsdMensajeEntity findById(Long id) {
        return pqrsdMensajeDao.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public void save(PqrsdMensajeEntity mensaje) {
        pqrsdMensajeDao.save(mensaje);
    }

    @Override
    @Transactional
    public void deleteById(Long id) {
        pqrsdMensajeDao.deleteById(id);
    }

    @Override
    @Transactional
    public PqrsdMensajeEntity update(PqrsdMensajeEntity mensaje) {
        return pqrsdMensajeDao.save(mensaje);
    }

    // ---------------- Message Logic ----------------

    /**
     * Retrieve all messages associated with a specific PQRSD request.
     *
     * @param idPqrsd Unique identifier of the PQRSD request
     * @return List of messages ordered by creation date ascending
     */
    @Override
    public List<PqrsdMensajeEntity> obtenerMensajesPorPqrsd(Long idPqrsd) {
        return pqrsdMensajeDao.findByPqrsd_IdPqrsdOrderByFechaCreacionAsc(idPqrsd);
    }

    /**
     * Create a text message linked to a PQRSD request.
     * 
     * @param idPqrsd ID of the PQRSD request
     * @param idFuncionario ID of the employee sending the message (nullable)
     * @param contenido Text content of the message
     * @return The saved PqrsdMensajeEntity
     */
    @Override
    @Transactional
    public PqrsdMensajeEntity crearMensajeTexto(Long idPqrsd, Long idFuncionario, String contenido) {
        PqrsdEntity pqrsd = pqrsdService.findById(idPqrsd);
        if (pqrsd == null) throw new RuntimeException("PQRSD not found");

        PqrsdMensajeEntity m = new PqrsdMensajeEntity();
        m.setPqrsd(pqrsd);
        m.setUsuario(pqrsd.getUsuario());
        if (idFuncionario != null) funcionarioDAO.findById(idFuncionario).ifPresent(m::setFuncionario);
        m.setTipoMensaje(TipoMensaje.TEXTO);
        m.setContenido(contenido);
        m.setFechaCreacion(LocalDateTime.now());

        PqrsdMensajeEntity saved = pqrsdMensajeDao.save(m);

        // Notify user only if the message was sent by an employee
        if (m.getFuncionario() != null) {
            enviarCorreoNotificacionMensaje(pqrsd);
        }

        return saved;
    }

    /**
     * Create a message with a file attachment linked to a PQRSD request.
     * 
     * @param idPqrsd ID of the PQRSD request
     * @param idFuncionario ID of the employee sending the message (nullable)
     * @param file File to attach
     * @param contenido Optional text content or description of the attachment
     * @return The saved PqrsdMensajeEntity
     * @throws Exception if file upload fails or file is empty
     */
    @Override
    @Transactional
    public PqrsdMensajeEntity crearMensajeAdjunto(Long idPqrsd, Long idFuncionario, MultipartFile file, String contenido) throws Exception {
        PqrsdEntity pqrsd = pqrsdService.findById(idPqrsd);
        if (pqrsd == null) throw new RuntimeException("PQRSD not found");
        if (file == null || file.isEmpty()) throw new RuntimeException("File is empty or null");

        // Upload file to Cloudinary
        Map res = cloudinaryStorageService.uploadFile(file);
        String fileUrl = (String) res.get("secure_url");

        PqrsdMensajeEntity m = new PqrsdMensajeEntity();
        m.setPqrsd(pqrsd);
        m.setUsuario(pqrsd.getUsuario());
        if (idFuncionario != null) funcionarioDAO.findById(idFuncionario).ifPresent(m::setFuncionario);
        m.setTipoMensaje(TipoMensaje.ADJUNTO);
        m.setContenido(contenido != null ? contenido.trim() : file.getOriginalFilename());
        m.setRutaArchivo(fileUrl);
        m.setTipoMime(file.getContentType());
        m.setFechaCreacion(LocalDateTime.now());

        PqrsdMensajeEntity saved = pqrsdMensajeDao.save(m);

        // Notify user only if the message was sent by an employee
        if (m.getFuncionario() != null) {
            enviarCorreoNotificacionMensaje(pqrsd);
        }

        return saved;
    }

    // ---------------- Helper Methods ----------------

    /**
     * Sends an email notification to the user about a new message in their PQRSD request.
     * 
     * @param pqrsd PQRSD entity to notify
     */
    private void enviarCorreoNotificacionMensaje(PqrsdEntity pqrsd) {
        try {
            if (pqrsd != null && pqrsd.getUsuario() != null && pqrsd.getUsuario().getCorreo() != null
                    && !pqrsd.getUsuario().getCorreo().isBlank()) {

                String correoDestino = pqrsd.getUsuario().getCorreo();
                String nombreUsuario = pqrsd.getUsuario().getNombre();
                String linkDetalle = appUrl + "/consultarPqrsd";

                emailService.enviarNotificacionMensaje(correoDestino, nombreUsuario, pqrsd.getRadicado(), linkDetalle);
            }
        } catch (Exception e) {
            System.err.println("Error sending message notification email: " + e.getMessage());
        }
    }
}
