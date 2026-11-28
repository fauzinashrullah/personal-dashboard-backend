package com.dashboard.personal.security;

import java.time.Instant;

import org.springframework.stereotype.Service;

import com.dashboard.personal.entity.RefreshToken;
import com.dashboard.personal.entity.User;
import com.dashboard.personal.exception.BadRequestException;
import com.dashboard.personal.repository.TokenRepository;
import com.dashboard.personal.service.TokenHashUtil;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class RefreshTokenService {
  
    private final TokenRepository tokenRepository;

    public User validate(String rawToken){
        
        if (rawToken == null || rawToken.isBlank()){
            throw new BadRequestException("Refresh token missing");
        }

        String hash = TokenHashUtil.hash(rawToken);

        RefreshToken token = tokenRepository
            .findByTokenHashWithUser(hash)
            .orElseThrow(() -> new BadRequestException("Refresh token missing"));

        if (token.isRevoked()){
            throw new BadRequestException("Refresh token revoked");
        }

        if (token.getExpiresAt().isBefore(Instant.now())){
            throw new BadRequestException("Refresh token expired");
        }

        return token.getUser();
    }
}
