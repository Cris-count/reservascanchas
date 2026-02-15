package com.reservacanchas.auth.controller;

import com.reservacanchas.auth.dto.LoginRequest;
import com.reservacanchas.auth.dto.RegisterRequest;
import com.reservacanchas.auth.dto.AuthResponse;
import com.reservacanchas.auth.service.AuthService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    // Endpoint para registrar un nuevo usuario
    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody RegisterRequest registerRequest) {
        authService.register(registerRequest);
        return ResponseEntity.ok(Map.of("message", "User registered successfully"));
    }

    // Endpoint para hacer login y obtener el JWT
    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@RequestBody LoginRequest loginRequest) {
        AuthResponse authResponse = authService.login(loginRequest);  // Llama al servicio de autenticación
        return ResponseEntity.ok(authResponse);  // Devuelve el token JWT
    }
}