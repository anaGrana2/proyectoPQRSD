package com.usta.proyectopqrsd.models.services;

import com.usta.proyectopqrsd.entities.AdjuntoRespuestaEntity;
import com.usta.proyectopqrsd.models.DAOS.AdjuntoRespuestaDAO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class AdjuntoRespuestaServiceImplement implements AdjuntoRespuestaService {

    @Autowired
    private AdjuntoRespuestaDAO adjuntoRespuestaDao;

    @Override
    @Transactional(readOnly = true)
    public List<AdjuntoRespuestaEntity> findAll() {
        return adjuntoRespuestaDao.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public AdjuntoRespuestaEntity findById(Long id) {
        return adjuntoRespuestaDao.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public void save(AdjuntoRespuestaEntity adjuntoRespuesta) {
        adjuntoRespuestaDao.save(adjuntoRespuesta);
    }

    @Override
    @Transactional
    public void deleteById(Long id) {
        adjuntoRespuestaDao.deleteById(id);
    }

    @Override
    @Transactional
    public AdjuntoRespuestaEntity update(AdjuntoRespuestaEntity adjuntoRespuesta) {
        return adjuntoRespuestaDao.save(adjuntoRespuesta);
    }
}