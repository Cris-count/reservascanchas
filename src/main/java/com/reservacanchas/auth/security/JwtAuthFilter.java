package com.reservacanchas.auth.security;

import com.reservacanchas.auth.service.JwtService;

import io.jsonwebtoken.Claims;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import javax.servlet.FilterChain;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@Component
public class JwtAuthFilter extends OncePerRequestFilter {

    private final JwtService jwtService;

    public JwtAuthFilter(JwtService jwtService) {
        this.jwtService = jwtService;
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
            throws ServletException, IOException {
        // Obtener el token JWT desde el encabezado Authorization
        String authorizationHeader = request.getHeader("Authorization");

        String email = null;
        String token = null;

        if (authorizationHeader != null && authorizationHeader.startsWith("Bearer ")) {
            token = authorizationHeader.substring(7); // Elimina la palabra "Bearer " del encabezado
            try {
                // Verificar el token y obtener el email del sujeto
                Claims claims = jwtService.validateTokenAndGetClaims(token);
                email = claims.getSubject();
                String role = claims.get("role", String.class);

                if (role != null) {
                    // Si el rol no tiene el prefijo ROLE_, lo añadimos (Spring Security lo espera
                    // por defecto para hasRole)
                    if (!role.startsWith("ROLE_")) {
                        role = "ROLE_" + role;
                    }

                    if (email != null && SecurityContextHolder.getContext().getAuthentication() == null) {
                        // Crear lista de autoridades
                        java.util.List<org.springframework.security.core.GrantedAuthority> authorities = java.util.Collections
                                .singletonList(
                                        new org.springframework.security.core.authority.SimpleGrantedAuthority(role));

                        // Si el usuario no está autenticado, crear un objeto de autenticación
                        UserDetails userDetails = new org.springframework.security.core.userdetails.User(email, "",
                                authorities);
                        UsernamePasswordAuthenticationToken authenticationToken = new UsernamePasswordAuthenticationToken(
                                userDetails, null, userDetails.getAuthorities());
                        authenticationToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));

                        // Establecer la autenticación en el contexto de seguridad
                        SecurityContextHolder.getContext().setAuthentication(authenticationToken);
                    }
                }
            } catch (Exception e) {
                System.out.println("Invalid JWT token: " + e.getMessage());
            }
        }
        // Eliminamos el bloque duplicado que estaba abajo y no tenía authorities

        filterChain.doFilter(request, response); // Continuar con la cadena de filtros
    }
}