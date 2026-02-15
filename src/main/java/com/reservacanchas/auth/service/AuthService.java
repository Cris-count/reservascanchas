package com.reservacanchas.auth.service;

import com.reservacanchas.auth.dto.LoginRequest;
import com.reservacanchas.auth.dto.RegisterRequest;
import com.reservacanchas.auth.dto.AuthResponse;

import com.reservacanchas.users.entity.User;
import com.reservacanchas.users.service.UserService;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final UserService userService;
    private final JwtService jwtService;
    private final org.springframework.security.crypto.password.PasswordEncoder passwordEncoder;

    public AuthService(UserService userService, JwtService jwtService,
            org.springframework.security.crypto.password.PasswordEncoder passwordEncoder) {
        this.userService = userService;
        this.jwtService = jwtService;
        this.passwordEncoder = passwordEncoder;
    }

    // Método para registrar un nuevo usuario
    public void register(RegisterRequest registerRequest) {
        // Verificar si el email ya está registrado
        if (userService.existsByEmail(registerRequest.getEmail())) {
            throw new RuntimeException("Email already in use");
        }

        // Crea un nuevo usuario
        User newUser = new User(
                registerRequest.getEmail(),
                passwordEncoder.encode(registerRequest.getPassword()),
                com.reservacanchas.common.enums.RoleEnum.valueOf(registerRequest.getRole()));

        userService.saveUser(newUser); // Guarda el usuario en la base de datos
    }

    // Método para hacer login y generar un JWT
    public AuthResponse login(LoginRequest loginRequest) {
        // Verificar las credenciales del usuario
        User user = userService.findByEmail(loginRequest.getEmail())
                .orElseThrow(() -> new RuntimeException("User not found"));

        // Verificar la contraseña
        if (!passwordEncoder.matches(loginRequest.getPassword(), user.getPassword())) {
            throw new RuntimeException("Invalid credentials");
        }

        // Generar el JWT
        String token = jwtService.generateToken(user.getEmail(), user.getRole().name());

        return new AuthResponse(token); // Devuelve el token JWT
    }
}