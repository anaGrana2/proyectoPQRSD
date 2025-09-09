package com.usta.proyectopqrsd.models.services;

import com.usta.proyectopqrsd.entities.EncuestaEntity;
import com.usta.proyectopqrsd.models.DAOS.EncuestaDAO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class EncuestaServiceImplement implements EncuestaService {

    @Autowired
    private EncuestaDAO encuestaDao;

    @Override
    @Transactional(readOnly = true)
    public List<EncuestaEntity> findAll() {
        return encuestaDao.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public EncuestaEntity findById(Long id) {
        return encuestaDao.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public void save(EncuestaEntity encuesta) {
        encuestaDao.save(encuesta);
    }

    @Override
    @Transactional
    public void deleteById(Long id) {
        encuestaDao.deleteById(id);
    }

    @Override
    @Transactional
    public EncuestaEntity update(EncuestaEntity encuesta) {
        return encuestaDao.save(encuesta);
    }
}