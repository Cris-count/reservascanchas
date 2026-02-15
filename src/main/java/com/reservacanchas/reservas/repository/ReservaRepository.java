package com.reservacanchas.reservas.repository;

import com.reservacanchas.reservas.entity.Reserva;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ReservaRepository extends JpaRepository<Reserva, Long> {
    java.util.List<Reserva> findByUser(com.reservacanchas.users.entity.User user);
}