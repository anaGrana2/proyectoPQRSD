package com.usta.proyectopqrsd.models.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.usta.proyectopqrsd.entities.PqrsdEntity;
import com.usta.proyectopqrsd.entities.PqrsdHistorialEstadoEntity;
import com.usta.proyectopqrsd.enums.EstadoPqrsd;
import com.usta.proyectopqrsd.models.DAOS.PqrsdDAO;

@Service
public class PqrsdServiceImplement implements PqrsdService {

    @Autowired
    private PqrsdDAO pqrsdDao;

    @Autowired
    private PqrsdHistorialEstadoService historialService;

    @Autowired
    private FuncionarioService funcionarioService;

    @Override
    @Transactional(readOnly = true)
    public List<PqrsdEntity> findAll() {
        return pqrsdDao.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public PqrsdEntity findById(Long id) {
        return pqrsdDao.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public void save(PqrsdEntity pqrsd) {
        pqrsdDao.save(pqrsd);
    }

    @Override
    @Transactional
    public void deleteById(Long id) {
        pqrsdDao.deleteById(id);
    }

    @Override
    @Transactional
    public PqrsdEntity update(PqrsdEntity pqrsd) {
        return pqrsdDao.save(pqrsd);
    }

    //CONSULTAR PQRSD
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

    @Override
    @Transactional
    public void actualizarEstado(PqrsdEntity pqrsd, EstadoPqrsd nuevoEstado, Long idFuncionario, String comentario) {
        EstadoPqrsd estadoAnterior = pqrsd.getEstado(); // guardamos el anterior
        pqrsd.setEstado(nuevoEstado); // actualizamos el estado actual
        pqrsdDao.save(pqrsd); // actualizamos PQRSD

        // Crear historial
        PqrsdHistorialEstadoEntity historial = new PqrsdHistorialEstadoEntity();
        historial.setPqrsd(pqrsd);
        historial.setEstadoAnterior(estadoAnterior);
        historial.setNuevoEstado(nuevoEstado);
        historial.setFuncionario(funcionarioService.findById(idFuncionario));
        historial.setComentario(comentario);

        historialService.save(historial);
    }
}
