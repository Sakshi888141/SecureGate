package com.securegate.securegate.controller;

import com.securegate.securegate.security.JwtService;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final JwtService jwtService;
    private final PasswordEncoder passwordEncoder;
    private final String adminUsername;
    private final String adminPasswordHash;
    private final String userPasswordHash;

    public AuthController(
            JwtService jwtService,
            PasswordEncoder passwordEncoder,
            @Value("${securegate.auth.username}") String adminUsername,
            @Value("${securegate.auth.password}") String adminPassword,
            @Value("${securegate.auth.user-password}") String userPassword) {

        this.jwtService = jwtService;
        this.passwordEncoder = passwordEncoder;
        this.adminUsername = adminUsername;
        this.adminPasswordHash = passwordEncoder.encode(adminPassword);
        this.userPasswordHash = passwordEncoder.encode(userPassword);
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(
            @RequestBody LoginRequest request) {

        String role = null;

        if (request.password() != null) {

            if (adminUsername.equals(request.username())
                    && passwordEncoder.matches(
                    request.password(), adminPasswordHash)) {

                role = "ADMIN";

            } else if ("user".equals(request.username())
                    && passwordEncoder.matches(
                    request.password(), userPasswordHash)) {

                role = "USER";
            }
        }

        if (role == null) {
            return ResponseEntity.status(401).body(Map.of(
                    "message", "Invalid username or password"
            ));
        }

        String token = jwtService.generateToken(
                request.username(), role);

        return ResponseEntity.ok(Map.of(
                "token", token,
                "tokenType", "Bearer",
                "role", role,
                "message", "Login successful"
        ));
    }

    public record LoginRequest(
            String username,
            String password) {
    }
}
