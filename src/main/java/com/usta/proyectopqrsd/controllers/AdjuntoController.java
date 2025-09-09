package com.usta.proyectopqrsd.controllers;

import com.usta.proyectopqrsd.entities.AdjuntoEntity;
import com.usta.proyectopqrsd.models.services.AdjuntoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/adjuntos")
public class AdjuntoController {

    @Autowired
    private AdjuntoService adjuntoService;

    @GetMapping
    public List<AdjuntoEntity> findAll() {
        return adjuntoService.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<AdjuntoEntity> findById(@PathVariable Long id) {
        AdjuntoEntity adjunto = adjuntoService.findById(id);
        if (adjunto == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(adjunto);
    }

    @PostMapping
    public ResponseEntity<AdjuntoEntity> create(@RequestBody AdjuntoEntity adjunto) {
        adjuntoService.save(adjunto);
        return ResponseEntity.status(HttpStatus.CREATED).body(adjunto);
    }

    @PutMapping("/{id}")
    public ResponseEntity<AdjuntoEntity> update(@PathVariable Long id, @RequestBody AdjuntoEntity adjunto) {
        AdjuntoEntity existing = adjuntoService.findById(id);
        if (existing == null) {
            return ResponseEntity.notFound().build();
        }
        adjunto.setIdAdjunto(id);
        AdjuntoEntity updated = adjuntoService.update(adjunto);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        AdjuntoEntity existing = adjuntoService.findById(id);
        if (existing == null) {
            return ResponseEntity.notFound().build();
        }
        adjuntoService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}