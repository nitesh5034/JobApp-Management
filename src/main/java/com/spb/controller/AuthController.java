package com.spb.controller;

import com.spb.dto.RegisterRequest;
import com.spb.entity.PortalRole;
import com.spb.entity.PortalUser;
import com.spb.repository.PortalUserRepository;

import jakarta.validation.Valid;

import org.springframework.http.*;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final PortalUserRepository repository;
    private final PasswordEncoder encoder;

    public AuthController(
            PortalUserRepository repository,
            PasswordEncoder encoder) {
        this.repository = repository;
        this.encoder = encoder;
    }

    @PostMapping("/register")
    public ResponseEntity<?> register(
            @Valid @RequestBody RegisterRequest request) {

        if (repository.existsByUsernameIgnoreCase(
                request.getUsername())) {
            return ResponseEntity.status(HttpStatus.CONFLICT)
                    .body(Map.of("message", "Username already exists"));
        }

        if (repository.existsByEmailIgnoreCase(
                request.getEmail())) {
            return ResponseEntity.status(HttpStatus.CONFLICT)
                    .body(Map.of("message", "Email already registered"));
        }

        PortalUser user = new PortalUser(
                request.getUsername().trim(),
                request.getEmail().trim().toLowerCase(),
                encoder.encode(request.getPassword()),
                PortalRole.APPLICANT
        );

        repository.save(user);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(Map.of("message", "Registration successful"));
    }

    @GetMapping("/me")
    public Map<String, Object> currentUser(
            Authentication authentication) {

        PortalUser user =
                (PortalUser) authentication.getPrincipal();

        return Map.of(
                "username", user.getUsername(),
                "email", user.getEmail(),
                "role", user.getRole().name()
        );
    }
}