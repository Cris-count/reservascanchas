package com.reservacanchas.users.service;

import com.reservacanchas.users.entity.User;
import com.reservacanchas.users.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    // Verificar si el email ya existe
    public boolean existsByEmail(String email) {
        return userRepository.existsByEmail(email);
    }

    // Guardar el usuario en la base de datos
    public void saveUser(User user) {
        userRepository.save(user);
    }

    // Buscar un usuario por email
    public Optional<User> findByEmail(String email) {
        return userRepository.findByEmail(email);
    }
}