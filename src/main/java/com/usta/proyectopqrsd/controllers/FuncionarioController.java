package com.usta.proyectopqrsd.controllers;

import com.usta.proyectopqrsd.entities.FuncionarioEntity;
import com.usta.proyectopqrsd.models.services.FuncionarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/funcionarios")
public class FuncionarioController {

    @Autowired
    private FuncionarioService funcionarioService;

    @GetMapping
    public List<FuncionarioEntity> findAll() {
        return funcionarioService.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<FuncionarioEntity> findById(@PathVariable Long id) {
        FuncionarioEntity entity = funcionarioService.findById(id);
        if (entity == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(entity);
    }

    @PostMapping
    public ResponseEntity<FuncionarioEntity> create(@RequestBody FuncionarioEntity entity) {
        funcionarioService.save(entity);
        return ResponseEntity.status(HttpStatus.CREATED).body(entity);
    }

    @PutMapping("/{id}")
    public ResponseEntity<FuncionarioEntity> update(@PathVariable Long id, @RequestBody FuncionarioEntity entity) {
        FuncionarioEntity existing = funcionarioService.findById(id);
        if (existing == null) {
            return ResponseEntity.notFound().build();
        }
        entity.setIdFuncionario(id);
        FuncionarioEntity updated = funcionarioService.update(entity);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        FuncionarioEntity existing = funcionarioService.findById(id);
        if (existing == null) {
            return ResponseEntity.notFound().build();
        }
        funcionarioService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}