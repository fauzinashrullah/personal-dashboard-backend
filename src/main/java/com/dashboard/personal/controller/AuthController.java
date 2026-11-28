package com.dashboard.personal.controller;

import com.dashboard.personal.dto.auth.AuthResponse;
import com.dashboard.personal.dto.auth.LoginRequest;
import com.dashboard.personal.dto.auth.RegisterRequest;
import com.dashboard.personal.dto.auth.TokenResponse;
import com.dashboard.personal.service.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import java.time.Duration;

import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseCookie;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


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

        AuthResponse response = authService.login(request);
        ResponseCookie cookie = createRefreshCookie(response.refreshToken());
        return ResponseEntity.ok()
            .header(
                HttpHeaders.SET_COOKIE,
                cookie.toString()
            )
            .body(response
        );
    }

    @PostMapping("/refresh")
    public ResponseEntity<?> refresh(
        @CookieValue(
            name = "refreshToken",
            required = false
        ) String refreshToken
    ) {
        return ResponseEntity.ok(authService.refresh(refreshToken));
        
    }
    
    

    private ResponseCookie createRefreshCookie(String token){
        return ResponseCookie.from("refreshToken", token)
                .httpOnly(true)
                .secure(true)
                .sameSite("Lax")
                .path("/api/auth")
                .maxAge(Duration.ofDays(30))
                .build();
    }
}