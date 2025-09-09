package com.usta.proyectopqrsd.models.DAOS;

import com.usta.proyectopqrsd.entities.EncuestaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EncuestaDAO extends JpaRepository<EncuestaEntity, Long> {
}