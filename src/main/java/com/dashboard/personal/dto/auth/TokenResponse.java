package com.dashboard.personal.dto.auth;

public record TokenResponse(
    String accessToken,
    String rawToken
) {}
