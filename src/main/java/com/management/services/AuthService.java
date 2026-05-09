package com.management.services;

import com.management.entities.User;
import com.management.models.Role;
import com.management.repositories.UserRepository;
import com.management.services.JwtService;
import jakarta.annotation.PostConstruct;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final UserRepository userRepository;
    private final JwtService jwtService;

    private final BCryptPasswordEncoder encoder =
            new BCryptPasswordEncoder();

    public AuthService(
            UserRepository userRepository,
            JwtService jwtService
    ) {
        this.userRepository = userRepository;
        this.jwtService = jwtService;
    }

    @PostConstruct
    public void initUsers() {

        if (userRepository.count() == 0) {

            userRepository.save(
                    User.builder()
                            .username("admin")
                            .password(encoder.encode("admin123"))
                            .role(Role.ROLE_ADMIN)
                            .build()
            );

            userRepository.save(
                    User.builder()
                            .username("user")
                            .password(encoder.encode("user123"))
                            .role(Role.ROLE_USER)
                            .build()
            );
        }
    }

    public String login(String username, String password) {

        User user = userRepository.findByUsername(username)
                .orElseThrow();

        if (!encoder.matches(password, user.getPassword())) {
            throw new RuntimeException("Invalid credentials");
        }

        return jwtService.generateToken(
                user.getUsername(),
                user.getRole().name()
        );
    }
}
