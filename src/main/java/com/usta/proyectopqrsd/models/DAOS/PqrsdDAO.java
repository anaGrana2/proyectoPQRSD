package com.usta.proyectopqrsd.models.DAOS;

import com.usta.proyectopqrsd.entities.PqrsdEntity;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PqrsdDAO extends JpaRepository<PqrsdEntity, Long> {
    Optional<PqrsdEntity> findByRadicado(String radicado);
}
