package com.dashboard.personal.dto.auth;

public record AuthResponse(
    String token,
    String refreshToken,
    String tokenType,
    Long userId,
    String username,
    String displayName
) {}