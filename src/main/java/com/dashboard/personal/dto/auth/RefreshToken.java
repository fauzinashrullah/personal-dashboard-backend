package com.dashboard.personal.dto.auth;

public record RefreshToken(
    String accessToken,
    String rawToken
) {}
