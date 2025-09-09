package com.usta.proyectopqrsd.models.DAOS;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.usta.proyectopqrsd.entities.PqrsdHistorialEstadoEntity;

@Repository
public interface PqrsdHistorialEstadoDAO extends JpaRepository<PqrsdHistorialEstadoEntity, Long> {

    List<PqrsdHistorialEstadoEntity> findByPqrsd_IdPqrsdOrderByFechaCambioAsc(Long idPqrsd);
}