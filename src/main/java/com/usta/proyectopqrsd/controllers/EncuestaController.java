package com.usta.proyectopqrsd.controllers;

import com.usta.proyectopqrsd.entities.EncuestaEntity;
import com.usta.proyectopqrsd.models.services.EncuestaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/encuestas")
public class EncuestaController {

    @Autowired
    private EncuestaService encuestaService;

    @GetMapping
    public List<EncuestaEntity> findAll() {
        return encuestaService.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<EncuestaEntity> findById(@PathVariable Long id) {
        EncuestaEntity entity = encuestaService.findById(id);
        if (entity == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(entity);
    }

    @PostMapping
    public ResponseEntity<EncuestaEntity> create(@RequestBody EncuestaEntity entity) {
        encuestaService.save(entity);
        return ResponseEntity.status(HttpStatus.CREATED).body(entity);
    }

    @PutMapping("/{id}")
    public ResponseEntity<EncuestaEntity> update(@PathVariable Long id, @RequestBody EncuestaEntity entity) {
        EncuestaEntity existing = encuestaService.findById(id);
        if (existing == null) {
            return ResponseEntity.notFound().build();
        }
        entity.setIdEncuesta(id);
        EncuestaEntity updated = encuestaService.update(entity);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        EncuestaEntity existing = encuestaService.findById(id);
        if (existing == null) {
            return ResponseEntity.notFound().build();
        }
        encuestaService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}