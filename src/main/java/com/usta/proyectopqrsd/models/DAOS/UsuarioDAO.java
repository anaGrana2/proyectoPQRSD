package com.usta.proyectopqrsd.models.DAOS;

import com.usta.proyectopqrsd.entities.UsuarioEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UsuarioDAO extends JpaRepository<UsuarioEntity, Long> {
}
