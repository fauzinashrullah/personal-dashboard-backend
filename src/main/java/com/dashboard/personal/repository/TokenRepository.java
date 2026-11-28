package com.dashboard.personal.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.dashboard.personal.entity.RefreshToken;


public interface TokenRepository extends JpaRepository<RefreshToken, Long> {
    @Query("""
        SELECT rt
        FROM RefreshToken rt
        JOIN FETCH rt.user
        WHERE rt.tokenHash = :tokenHash
    """)
    Optional<RefreshToken> findByTokenHashWithUser(
        @Param("tokenHash") String tokenHash
    );
}
