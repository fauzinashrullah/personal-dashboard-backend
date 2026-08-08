package com.dashboard.personal.controller;

import com.dashboard.personal.dto.auth.AuthResponse;
import com.dashboard.personal.dto.auth.LoginRequest;
import com.dashboard.personal.dto.auth.RegisterRequest;
import com.dashboard.personal.service.AuthService;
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
    public ResponseEntity<AuthResponse> register(@Valid @RequestBody RegisterRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(authService.register(request));
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@Valid @RequestBody LoginRequest request) {

        System.out.println("LOGIN HIT");
        System.out.println("username = " + request.getUsername());
        return ResponseEntity.ok(authService.login(request));
    }
}