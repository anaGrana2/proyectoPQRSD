package com.usta.proyectopqrsd.models.services;

import com.usta.proyectopqrsd.entities.AdjuntoEntity;
import com.usta.proyectopqrsd.models.DAOS.AdjuntoDAO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class AdjuntoServiceImplement implements AdjuntoService {

    @Autowired
    private AdjuntoDAO adjuntoDao;

    @Override
    @Transactional(readOnly = true)
    public List<AdjuntoEntity> findAll() {
        return adjuntoDao.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public AdjuntoEntity findById(Long id) {
        return adjuntoDao.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public void save(AdjuntoEntity adjunto) {
        adjuntoDao.save(adjunto);
    }

    @Override
    @Transactional
    public void deleteById(Long id) {
        adjuntoDao.deleteById(id);
    }

    @Override
    @Transactional
    public AdjuntoEntity update(AdjuntoEntity adjunto) {
        return adjuntoDao.save(adjunto);
    }
}