package com.usta.proyectopqrsd.controllers;

import com.usta.proyectopqrsd.entities.AdjuntoRespuestaEntity;
import com.usta.proyectopqrsd.models.services.AdjuntoRespuestaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/adjuntos-respuesta")
public class AdjuntoRespuestaController {

    @Autowired
    private AdjuntoRespuestaService adjuntoRespuestaService;

    @GetMapping
    public List<AdjuntoRespuestaEntity> findAll() {
        return adjuntoRespuestaService.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<AdjuntoRespuestaEntity> findById(@PathVariable Long id) {
        AdjuntoRespuestaEntity entity = adjuntoRespuestaService.findById(id);
        if (entity == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(entity);
    }

    @PostMapping
    public ResponseEntity<AdjuntoRespuestaEntity> create(@RequestBody AdjuntoRespuestaEntity entity) {
        adjuntoRespuestaService.save(entity);
        return ResponseEntity.status(HttpStatus.CREATED).body(entity);
    }

    @PutMapping("/{id}")
    public ResponseEntity<AdjuntoRespuestaEntity> update(@PathVariable Long id, @RequestBody AdjuntoRespuestaEntity entity) {
        AdjuntoRespuestaEntity existing = adjuntoRespuestaService.findById(id);
        if (existing == null) {
            return ResponseEntity.notFound().build();
        }
        entity.setIdAdjunto(id);
        AdjuntoRespuestaEntity updated = adjuntoRespuestaService.update(entity);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        AdjuntoRespuestaEntity existing = adjuntoRespuestaService.findById(id);
        if (existing == null) {
            return ResponseEntity.notFound().build();
        }
        adjuntoRespuestaService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}