package com.usta.proyectopqrsd.controllers;

import com.usta.proyectopqrsd.entities.PqrsdEntity;
import com.usta.proyectopqrsd.models.services.PqrsdService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/pqrsd")
public class PqrsdController {

    @Autowired
    private PqrsdService pqrsdService;

    @GetMapping
    public List<PqrsdEntity> findAll() {
        return pqrsdService.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<PqrsdEntity> findById(@PathVariable Long id) {
        PqrsdEntity entity = pqrsdService.findById(id);
        if (entity == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(entity);
    }

    @PostMapping
    public ResponseEntity<PqrsdEntity> create(@RequestBody PqrsdEntity entity) {
        pqrsdService.save(entity);
        return ResponseEntity.status(HttpStatus.CREATED).body(entity);
    }

    @PutMapping("/{id}")
    public ResponseEntity<PqrsdEntity> update(@PathVariable Long id, @RequestBody PqrsdEntity entity) {
        PqrsdEntity existing = pqrsdService.findById(id);
        if (existing == null) {
            return ResponseEntity.notFound().build();
        }
        entity.setIdPqrsd(id);
        PqrsdEntity updated = pqrsdService.update(entity);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        PqrsdEntity existing = pqrsdService.findById(id);
        if (existing == null) {
            return ResponseEntity.notFound().build();
        }
        pqrsdService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}