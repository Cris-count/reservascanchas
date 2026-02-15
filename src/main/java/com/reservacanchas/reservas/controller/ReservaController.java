package com.reservacanchas.reservas.controller;

import com.reservacanchas.reservas.dto.CreateReservaRequest;
import com.reservacanchas.reservas.dto.UpdateReservaRequest;
import com.reservacanchas.reservas.service.ReservaService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/reservas")
public class ReservaController {

    private final ReservaService reservaService;

    public ReservaController(ReservaService reservaService) {
        this.reservaService = reservaService;
    }

    // Crear una nueva reserva
    @PostMapping
    public ResponseEntity<?> createReserva(@RequestBody CreateReservaRequest request) {
        return ResponseEntity.status(201).body(reservaService.createReserva(request));
    }

    // Obtener todas las reservas
    @GetMapping
    public ResponseEntity<?> getAllReservas() {
        return ResponseEntity.ok(reservaService.getAllReservas());
    }

    // Obtener las reservas del usuario autenticado
    @GetMapping("/mias")
    public ResponseEntity<?> getMisReservas() {
        return ResponseEntity.ok(reservaService.getMisReservas());
    }

    // Actualizar una reserva
    @PutMapping("/{id}")
    public ResponseEntity<?> updateReserva(@PathVariable Long id, @RequestBody UpdateReservaRequest request) {
        return ResponseEntity.ok(reservaService.updateReserva(id, request));
    }

    // Eliminar una reserva
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteReserva(@PathVariable Long id) {
        reservaService.deleteReserva(id);
        return ResponseEntity.noContent().build();
    }
}