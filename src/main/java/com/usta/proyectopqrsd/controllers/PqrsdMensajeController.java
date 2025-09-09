package com.usta.proyectopqrsd.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.usta.proyectopqrsd.entities.PqrsdMensajeEntity;
import com.usta.proyectopqrsd.models.services.PqrsdMensajeService;

@RestController
@RequestMapping("/api/mensajes")
public class PqrsdMensajeController {

    @Autowired
    private PqrsdMensajeService mensajeService;

    @GetMapping
    public List<PqrsdMensajeEntity> findAll() {
        return mensajeService.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<PqrsdMensajeEntity> findById(@PathVariable Long id) {
        PqrsdMensajeEntity entity = mensajeService.findById(id);
        if (entity == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(entity);
    }

    @PostMapping
    public ResponseEntity<PqrsdMensajeEntity> create(@RequestBody PqrsdMensajeEntity entity) {
        mensajeService.save(entity);
        return ResponseEntity.status(HttpStatus.CREATED).body(entity);
    }

    @PutMapping("/{id}")
    public ResponseEntity<PqrsdMensajeEntity> update(@PathVariable Long id, @RequestBody PqrsdMensajeEntity entity) {
        PqrsdMensajeEntity existing = mensajeService.findById(id);
        if (existing == null) {
            return ResponseEntity.notFound().build();
        }
        entity.setIdMensaje(id);
        PqrsdMensajeEntity updated = mensajeService.update(entity);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        PqrsdMensajeEntity existing = mensajeService.findById(id);
        if (existing == null) {
            return ResponseEntity.notFound().build();
        }
        mensajeService.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    
}