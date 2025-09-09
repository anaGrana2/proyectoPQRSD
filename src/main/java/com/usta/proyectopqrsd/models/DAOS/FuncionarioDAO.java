package com.usta.proyectopqrsd.models.DAOS;

import com.usta.proyectopqrsd.entities.FuncionarioEntity;
import com.usta.proyectopqrsd.enums.RolFuncionario;

import java.util.List;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FuncionarioDAO extends JpaRepository<FuncionarioEntity, Long> {
      
    //---------------------SUPER ADMIN------------------------------------------------
      
    List<FuncionarioEntity> findByRol(RolFuncionario rol);
    
    void deleteById(Long id);

    boolean existsByCorreo(String correo);
}