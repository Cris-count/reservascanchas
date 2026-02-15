package com.reservacanchas.canchas.service;

import com.reservacanchas.canchas.dto.CreateCanchaRequest;
import com.reservacanchas.canchas.dto.UpdateCanchaRequest;
import com.reservacanchas.canchas.entity.Cancha;
import com.reservacanchas.canchas.repository.CanchaRepository;
import org.springframework.stereotype.Service;

@Service
public class CanchaService {

    private final CanchaRepository canchaRepository;

    public CanchaService(CanchaRepository canchaRepository) {
        this.canchaRepository = canchaRepository;
    }

    public Cancha createCancha(CreateCanchaRequest request) {
        Cancha cancha = new Cancha(request.getNombre(), request.getTipo(), request.isDisponible());
        return canchaRepository.save(cancha);
    }

    public Cancha updateCancha(Long id, UpdateCanchaRequest request) {
        Cancha cancha = canchaRepository.findById(id).orElseThrow(() -> new RuntimeException("Cancha no encontrada"));
        cancha.setNombre(request.getNombre());
        cancha.setTipo(request.getTipo());
        cancha.setDisponible(request.isDisponible());
        return canchaRepository.save(cancha);
    }

    public void deleteCancha(Long id) {
        canchaRepository.deleteById(id);
    }

    public Iterable<Cancha> getAllCanchas() {
        return canchaRepository.findAll();
    }
}