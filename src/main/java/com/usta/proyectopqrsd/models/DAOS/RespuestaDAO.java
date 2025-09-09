package com.usta.proyectopqrsd.models.DAOS;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.usta.proyectopqrsd.entities.PqrsdEntity;
import com.usta.proyectopqrsd.entities.RespuestaEntity;

@Repository
public interface RespuestaDAO extends JpaRepository<RespuestaEntity, Long> {
    
    List<RespuestaEntity> findByPqrsd_IdPqrsdOrderByFechaRespuestaAsc(Long idPqrsd);

    List<RespuestaEntity> findByPqrsdOrderByFechaRespuestaAsc(PqrsdEntity pqrsd);
}
