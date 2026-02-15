package com.reservacanchas.users.repository;

import com.reservacanchas.users.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    // Verifica si el email ya está registrado
    boolean existsByEmail(String email);

    // Buscar usuario por email
    Optional<User> findByEmail(String email);  // Cambié Object por User
}