package com.usta.proyectopqrsd.models.DAOS;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.usta.proyectopqrsd.entities.PqrsdMensajeEntity;

@Repository
public interface PqrsdMensajeDAO extends JpaRepository<PqrsdMensajeEntity, Long> {
    List<PqrsdMensajeEntity> findByPqrsd_IdPqrsdOrderByFechaCreacionAsc(Long idPqrsd);
}