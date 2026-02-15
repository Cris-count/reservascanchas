package com.reservacanchas.common.config;

import com.reservacanchas.canchas.entity.Cancha;
import com.reservacanchas.canchas.repository.CanchaRepository;
import com.reservacanchas.common.enums.RoleEnum;
import com.reservacanchas.users.entity.User;
import com.reservacanchas.users.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class DataSeeder implements CommandLineRunner {

    private final UserRepository userRepository;
    private final CanchaRepository canchaRepository;
    private final PasswordEncoder passwordEncoder;

    public DataSeeder(UserRepository userRepository, CanchaRepository canchaRepository,
                      PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.canchaRepository = canchaRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) {
        if (userRepository.count() == 0) {
            // Usuario ADMIN - email: admin@reservacanchas.com, password: admin123
            userRepository.save(new User("admin@reservacanchas.com",
                    passwordEncoder.encode("admin123"), RoleEnum.ADMIN));
            // Usuario USER - email: user@example.com, password: user123
            userRepository.save(new User("user@example.com",
                    passwordEncoder.encode("user123"), RoleEnum.USER));
            System.out.println(">>> Usuarios de ejemplo creados: admin@reservacanchas.com / user@example.com");
        }

        if (this.canchaRepository.count() == 0) {
            this.canchaRepository.save(new Cancha("Cancha Fútbol 5", "Fútbol 5", true));
            this.canchaRepository.save(new Cancha("Cancha Fútbol 11", "Fútbol 11", true));
            this.canchaRepository.save(new Cancha("Cancha Tenis", "Tenis", true));
            System.out.println(">>> Canchas de ejemplo creadas: 3 canchas");
        }
    }
}
