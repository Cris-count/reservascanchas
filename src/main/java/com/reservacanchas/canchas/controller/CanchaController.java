package com.reservacanchas.canchas.controller;

import com.reservacanchas.canchas.dto.CreateCanchaRequest;
import com.reservacanchas.canchas.dto.UpdateCanchaRequest;
import com.reservacanchas.canchas.service.CanchaService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/canchas")
public class CanchaController {

    private final CanchaService canchaService;

    public CanchaController(CanchaService canchaService) {
        this.canchaService = canchaService;
    }

    // Listar todas las canchas
    @GetMapping
    public ResponseEntity<?> getAllCanchas() {
        return ResponseEntity.ok(canchaService.getAllCanchas());
    }

    // Crear una nueva cancha
    @PostMapping
    public ResponseEntity<?> createCancha(@RequestBody CreateCanchaRequest request) {
        return ResponseEntity.status(201).body(canchaService.createCancha(request));
    }

    // Actualizar una cancha existente
    @PutMapping("/{id}")
    public ResponseEntity<?> updateCancha(@PathVariable Long id, @RequestBody UpdateCanchaRequest request) {
        return ResponseEntity.ok(canchaService.updateCancha(id, request));
    }

    // Eliminar una cancha
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteCancha(@PathVariable Long id) {
        canchaService.deleteCancha(id);
        return ResponseEntity.noContent().build();
    }
}