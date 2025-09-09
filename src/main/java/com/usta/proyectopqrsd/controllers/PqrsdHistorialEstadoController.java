package com.usta.proyectopqrsd.controllers;

import com.usta.proyectopqrsd.entities.PqrsdHistorialEstadoEntity;
import com.usta.proyectopqrsd.models.services.PqrsdHistorialEstadoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/pqrsd-historial")
public class PqrsdHistorialEstadoController {

    @Autowired
    private PqrsdHistorialEstadoService historialService;

    @GetMapping
    public List<PqrsdHistorialEstadoEntity> findAll() {
        return historialService.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<PqrsdHistorialEstadoEntity> findById(@PathVariable Long id) {
        PqrsdHistorialEstadoEntity entity = historialService.findById(id);
        if (entity == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(entity);
    }

    @PostMapping
    public ResponseEntity<PqrsdHistorialEstadoEntity> create(@RequestBody PqrsdHistorialEstadoEntity entity) {
        historialService.save(entity);
        return ResponseEntity.status(HttpStatus.CREATED).body(entity);
    }

    @PutMapping("/{id}")
    public ResponseEntity<PqrsdHistorialEstadoEntity> update(@PathVariable Long id, @RequestBody PqrsdHistorialEstadoEntity entity) {
        PqrsdHistorialEstadoEntity existing = historialService.findById(id);
        if (existing == null) {
            return ResponseEntity.notFound().build();
        }
        entity.setIdHistorial(id);
        PqrsdHistorialEstadoEntity updated = historialService.update(entity);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        PqrsdHistorialEstadoEntity existing = historialService.findById(id);
        if (existing == null) {
            return ResponseEntity.notFound().build();
        }
        historialService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}