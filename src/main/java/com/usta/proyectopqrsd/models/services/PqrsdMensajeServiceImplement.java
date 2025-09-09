package com.usta.proyectopqrsd.models.services;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import com.usta.proyectopqrsd.entities.PqrsdEntity;
import com.usta.proyectopqrsd.entities.PqrsdMensajeEntity;
import com.usta.proyectopqrsd.enums.TipoMensaje;
import com.usta.proyectopqrsd.models.DAOS.FuncionarioDAO;
import com.usta.proyectopqrsd.models.DAOS.PqrsdMensajeDAO;

@Service
public class PqrsdMensajeServiceImplement implements PqrsdMensajeService {

    @Autowired
    private PqrsdMensajeDAO pqrsdMensajeDao;

    @Autowired
    private PqrsdService pqrsdService;

    @Autowired
    private CloudinaryService cloudinaryService;

    @Autowired
    private FuncionarioDAO funcionarioDAO;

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

    // ---------------------
    @Override
    public List<PqrsdMensajeEntity> obtenerMensajesPorPqrsd(Long idPqrsd) {
        return pqrsdMensajeDao.findByPqrsd_IdPqrsdOrderByFechaCreacionAsc(idPqrsd);
    }

    @Override
    @Transactional
    public PqrsdMensajeEntity crearMensajeTexto(Long idPqrsd, Long idFuncionario, String contenido) {
        PqrsdEntity pqrsd = pqrsdService.findById(idPqrsd);
        if (pqrsd == null) {
            throw new RuntimeException("PQRSD no encontrada");
        }

        PqrsdMensajeEntity m = new PqrsdMensajeEntity();
        m.setPqrsd(pqrsd);
        m.setUsuario(pqrsd.getUsuario());
        if (idFuncionario != null) {
            funcionarioDAO.findById(idFuncionario).ifPresent(m::setFuncionario);
        }
        m.setTipoMensaje(TipoMensaje.TEXTO);
        m.setContenido(contenido);
        m.setFechaCreacion(LocalDateTime.now());

        return pqrsdMensajeDao.save(m);
    }

    @Override
    @Transactional
    public PqrsdMensajeEntity crearMensajeAdjunto(Long idPqrsd, Long idFuncionario, MultipartFile file, String contenido) throws Exception {
    PqrsdEntity pqrsd = pqrsdService.findById(idPqrsd);
    if (pqrsd == null) throw new RuntimeException("PQRSD no encontrada");
    if (file == null || file.isEmpty()) throw new RuntimeException("Archivo vacío o nulo");

    // Subida a Cloudinary
    Map<String, Object> uploadResult = cloudinaryService.upload(file, "pqrsd/" + idPqrsd + "/mensajes", System.currentTimeMillis() + "", "raw");
    String fileUrl = (String) uploadResult.get("secure_url");

    PqrsdMensajeEntity m = new PqrsdMensajeEntity();
    m.setPqrsd(pqrsd);
    m.setUsuario(pqrsd.getUsuario());
    if (idFuncionario != null) funcionarioDAO.findById(idFuncionario).ifPresent(m::setFuncionario);
    m.setTipoMensaje(TipoMensaje.ADJUNTO);
    m.setContenido(contenido != null ? contenido.trim() : file.getOriginalFilename()); // guarda texto si hay
    m.setRutaArchivo(fileUrl);
    m.setTipoMime(file.getContentType());
    m.setFechaCreacion(LocalDateTime.now());

    return pqrsdMensajeDao.save(m);
}

    // Helper que devuelve nombre limpio (sin extensión, sin espacios, solo caracteres seguros)
    private String sanitizeFileName(String name) {
        if (name == null) return "file";
        int lastDot = name.lastIndexOf('.');
        String withoutExt = lastDot > 0 ? name.substring(0, lastDot) : name;
        // reemplaza espacios por guion bajo y elimina caracteres no alfanuméricos excepto _-
        String s = withoutExt.replaceAll("\\s+", "_");
        s = s.replaceAll("[^A-Za-z0-9_\\-]", "");
        if (s.isBlank()) return "file";
        return s;
    }
}