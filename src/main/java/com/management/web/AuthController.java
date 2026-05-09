package com.management.web;

import com.management.models.AuthRequest;
import com.management.models.AuthResponse;
import com.management.services.AuthService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/login")
    public AuthResponse login(
            @RequestBody AuthRequest request
    ) {

        String token =
                authService.login(
                        request.getUsername(),
                        request.getPassword()
                );

        return new AuthResponse(token);
    }
}
