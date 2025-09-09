package com.usta.proyectopqrsd.models.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.usta.proyectopqrsd.entities.PqrsdHistorialEstadoEntity;
import com.usta.proyectopqrsd.models.DAOS.PqrsdHistorialEstadoDAO;

@Service
public class PqrsdHistorialEstadoServiceImplement implements PqrsdHistorialEstadoService {

    @Autowired
    private PqrsdHistorialEstadoDAO pqrsdHistorialEstadoDao;

    @Override
    @Transactional(readOnly = true)
    public List<PqrsdHistorialEstadoEntity> findAll() {
        return pqrsdHistorialEstadoDao.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public PqrsdHistorialEstadoEntity findById(Long id) {
        return pqrsdHistorialEstadoDao.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public void save(PqrsdHistorialEstadoEntity historial) {
        pqrsdHistorialEstadoDao.save(historial);
    }

    @Override
    @Transactional
    public void deleteById(Long id) {
        pqrsdHistorialEstadoDao.deleteById(id);
    }

    @Override
    @Transactional
    public PqrsdHistorialEstadoEntity update(PqrsdHistorialEstadoEntity historial) {
        return pqrsdHistorialEstadoDao.save(historial);
    }

    //---------
    @Override
    public List<PqrsdHistorialEstadoEntity> obtenerHistorialPorPqrsd(Long idPqrsd) {
        return pqrsdHistorialEstadoDao.findByPqrsd_IdPqrsdOrderByFechaCambioAsc(idPqrsd);
    }
}