package com.reservacanchas.reservas.service;

import com.reservacanchas.canchas.entity.Cancha;
import com.reservacanchas.reservas.dto.CreateReservaRequest;
import com.reservacanchas.reservas.dto.UpdateReservaRequest;
import com.reservacanchas.reservas.entity.Reserva;
import com.reservacanchas.reservas.repository.ReservaRepository;
import com.reservacanchas.canchas.repository.CanchaRepository;
import com.reservacanchas.users.service.UserService;
import org.springframework.stereotype.Service;

@Service
public class ReservaService {

    private final ReservaRepository reservaRepository;
    private final CanchaRepository canchaRepository;
    private final UserService userService; // Usado para obtener el usuario autenticado

    public ReservaService(ReservaRepository reservaRepository, CanchaRepository canchaRepository,
            UserService userService) {
        this.reservaRepository = reservaRepository;
        this.canchaRepository = canchaRepository;
        this.userService = userService;
    }

    public Reserva createReserva(CreateReservaRequest request) {
        Cancha cancha = canchaRepository.findById(request.getCanchaId())
                .orElseThrow(() -> new RuntimeException("Cancha no encontrada"));

        // Obtener el usuario autenticado
        String email = org.springframework.security.core.context.SecurityContextHolder.getContext().getAuthentication()
                .getName();
        com.reservacanchas.users.entity.User user = userService.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        java.time.LocalDate fecha = java.time.LocalDate.parse(request.getFecha());
        java.time.LocalTime hora = java.time.LocalTime.parse(request.getHora());

        // Aquí podrías añadir validaciones adicionales (por ejemplo, verificar si el
        // usuario ya tiene una reserva en la misma fecha)
        Reserva reserva = new Reserva(cancha, user, fecha, hora);
        return reservaRepository.save(reserva);
    }

    public Iterable<Reserva> getAllReservas() {
        return reservaRepository.findAll();
    }

    public Iterable<Reserva> getMisReservas() {
        // Obtener el usuario autenticado
        String email = org.springframework.security.core.context.SecurityContextHolder.getContext().getAuthentication()
                .getName();
        com.reservacanchas.users.entity.User user = userService.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        return reservaRepository.findByUser(user);
    }

    public Reserva updateReserva(Long id, UpdateReservaRequest request) {
        Reserva reserva = reservaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Reserva no encontrada"));

        // Validar que el usuario sea dueño de la reserva o admin (pendiente, asumimos
        // que puede actualizar por ahora o que el controlador filtra)

        Cancha cancha = canchaRepository.findById(request.getCanchaId())
                .orElseThrow(() -> new RuntimeException("Cancha no encontrada"));

        reserva.setCancha(cancha);
        reserva.setFecha(java.time.LocalDate.parse(request.getFecha()));
        reserva.setHora(java.time.LocalTime.parse(request.getHora()));
        return reservaRepository.save(reserva);
    }

    public void deleteReserva(Long id) {
        reservaRepository.deleteById(id);
    }
}