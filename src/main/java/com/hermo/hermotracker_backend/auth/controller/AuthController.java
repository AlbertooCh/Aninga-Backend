package com.hermo.hermotracker_backend.auth.controller;

import com.hermo.hermotracker_backend.auth.dto.LoginRequestDTO;
import com.hermo.hermotracker_backend.auth.dto.RegisterRequestDTO;
import com.hermo.hermotracker_backend.auth.service.AuthService;
import com.hermo.hermotracker_backend.user.dto.UserResponseDTO;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/register")
    public ResponseEntity<UserResponseDTO> register(@Valid @RequestBody RegisterRequestDTO registerRequestDTO) {
        UserResponseDTO response = authService.register(registerRequestDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PostMapping("/login")
    public ResponseEntity<UserResponseDTO> login(@Valid @RequestBody LoginRequestDTO loginRequestDTO) {
        UserResponseDTO response = authService.login(loginRequestDTO);
        return ResponseEntity.ok(response);
    }
}