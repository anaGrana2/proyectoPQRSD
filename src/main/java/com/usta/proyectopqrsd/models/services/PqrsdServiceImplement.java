package com.usta.proyectopqrsd.models.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.usta.proyectopqrsd.entities.PqrsdEntity;
import com.usta.proyectopqrsd.entities.PqrsdHistorialEstadoEntity;
import com.usta.proyectopqrsd.enums.EstadoPqrsd;
import com.usta.proyectopqrsd.models.DAOS.PqrsdDAO;

/**
 * Implementation of PqrsdService interface.
 * 
 * Provides concrete methods to manage PQRSD (Petitions, Complaints, Claims, Suggestions, Denunciations) requests,
 * including CRUD operations, consulting by radicado, and updating the status with historical tracking.
 */
@Service
public class PqrsdServiceImplement implements PqrsdService {

    @Autowired
    private PqrsdDAO pqrsdDao;

    @Autowired
    private PqrsdHistorialEstadoService historialService;

    @Autowired
    private FuncionarioService funcionarioService;

    // ---------------- Basic CRUD Operations ----------------

    /**
     * Retrieve all PQRSD requests.
     * 
     * @return List of all PqrsdEntity objects
     */
    @Override
    @Transactional(readOnly = true)
    public List<PqrsdEntity> findAll() {
        return pqrsdDao.findAll();
    }

    /**
     * Find a PQRSD by its database ID.
     * 
     * @param id Unique identifier of the PQRSD
     * @return PqrsdEntity if found, otherwise null
     */
    @Override
    @Transactional(readOnly = true)
    public PqrsdEntity findById(Long id) {
        return pqrsdDao.findById(id).orElse(null);
    }

    /**
     * Save a new PQRSD request.
     * 
     * @param pqrsd The PqrsdEntity to save
     */
    @Override
    @Transactional
    public void save(PqrsdEntity pqrsd) {
        pqrsdDao.save(pqrsd);
    }

    /**
     * Delete a PQRSD request by ID.
     * 
     * @param id Unique identifier of the PQRSD to delete
     */
    @Override
    @Transactional
    public void deleteById(Long id) {
        pqrsdDao.deleteById(id);
    }

    /**
     * Update an existing PQRSD request.
     * 
     * @param pqrsd PqrsdEntity containing updated data
     * @return The updated PqrsdEntity
     */
    @Override
    @Transactional
    public PqrsdEntity update(PqrsdEntity pqrsd) {
        return pqrsdDao.save(pqrsd);
    }

    // ---------------- PQRSD Consultation ----------------

    /**
     * Consult a PQRSD request by radicado number.
     * If esAnonimo is false, validates that the provided user identification matches the request.
     * 
     * @param radicado The unique radicado number of the PQRSD
     * @param identificacion The user's identification number (ignored if esAnonimo is true)
     * @param esAnonimo Boolean flag to indicate if the consultation is anonymous
     * @return The corresponding PqrsdEntity
     * @throws RuntimeException if the radicado does not exist or identification does not match
     */
    @Override
    public PqrsdEntity consultarPqrsd(String radicado, String identificacion, boolean esAnonimo) {
        PqrsdEntity pqrsd = pqrsdDao.findByRadicado(radicado)
                .orElseThrow(() -> new RuntimeException("El radicado no existe"));

        if (!esAnonimo) {
            String idUsuario = pqrsd.getUsuario().getIdentificacion();
            if (idUsuario == null || !idUsuario.equals(identificacion)) {
                throw new RuntimeException("El radicado no corresponde al número de identificación");
            }
        }
        return pqrsd;
    }

    // ---------------- Status Update with Historical Tracking ----------------

    /**
     * Update the status of a PQRSD request and create a historical record.
     * 
     * @param pqrsd The PqrsdEntity to update
     * @param nuevoEstado The new EstadoPqrsd
     * @param idFuncionario ID of the employee performing the update
     * @param comentario Optional comment explaining the change
     */
    @Override
    @Transactional
    public void actualizarEstado(PqrsdEntity pqrsd, EstadoPqrsd nuevoEstado, Long idFuncionario, String comentario) {
        // Store previous state
        EstadoPqrsd estadoAnterior = pqrsd.getEstado();
        // Update current state
        pqrsd.setEstado(nuevoEstado);
        pqrsdDao.save(pqrsd); // persist PQRSD changes

        // Create historical record
        PqrsdHistorialEstadoEntity historial = new PqrsdHistorialEstadoEntity();
        historial.setPqrsd(pqrsd);
        historial.setEstadoAnterior(estadoAnterior);
        historial.setNuevoEstado(nuevoEstado);
        historial.setFuncionario(funcionarioService.findById(idFuncionario));
        historial.setComentario(comentario);

        historialService.save(historial);
    }
}
