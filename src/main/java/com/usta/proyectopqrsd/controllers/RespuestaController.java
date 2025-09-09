package com.usta.proyectopqrsd.controllers;

import com.usta.proyectopqrsd.entities.RespuestaEntity;
import com.usta.proyectopqrsd.models.services.RespuestaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/respuestas")
public class RespuestaController {

    @Autowired
    private RespuestaService respuestaService;

    @GetMapping
    public List<RespuestaEntity> findAll() {
        return respuestaService.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<RespuestaEntity> findById(@PathVariable Long id) {
        RespuestaEntity entity = respuestaService.findById(id);
        if (entity == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(entity);
    }

    @PostMapping
    public ResponseEntity<RespuestaEntity> create(@RequestBody RespuestaEntity entity) {
        respuestaService.save(entity);
        return ResponseEntity.status(HttpStatus.CREATED).body(entity);
    }

    @PutMapping("/{id}")
    public ResponseEntity<RespuestaEntity> update(@PathVariable Long id, @RequestBody RespuestaEntity entity) {
        RespuestaEntity existing = respuestaService.findById(id);
        if (existing == null) {
            return ResponseEntity.notFound().build();
        }
        entity.setIdRespuesta(id);
        RespuestaEntity updated = respuestaService.update(entity);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        RespuestaEntity existing = respuestaService.findById(id);
        if (existing == null) {
            return ResponseEntity.notFound().build();
        }
        respuestaService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}