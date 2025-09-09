package com.usta.proyectopqrsd.models.DAOS;

import com.usta.proyectopqrsd.entities.AdjuntoRespuestaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AdjuntoRespuestaDAO extends JpaRepository<AdjuntoRespuestaEntity, Long> {
}