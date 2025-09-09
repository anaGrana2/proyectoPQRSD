package com.usta.proyectopqrsd.models.DAOS;

import com.usta.proyectopqrsd.entities.AdjuntoEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AdjuntoDAO extends JpaRepository<AdjuntoEntity, Long> {
}