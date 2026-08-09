package com.dashboard.personal.service;

import com.dashboard.personal.dto.auth.AuthResponse;
import com.dashboard.personal.dto.auth.LoginRequest;
import com.dashboard.personal.dto.auth.RegisterRequest;
import com.dashboard.personal.entity.CategoryLimit;
import com.dashboard.personal.entity.Expense;
import com.dashboard.personal.entity.User;
import com.dashboard.personal.exception.BadRequestException;
import com.dashboard.personal.repository.CategoryLimitRepository;
import com.dashboard.personal.repository.UserRepository;
import com.dashboard.personal.security.JwtService;
import com.dashboard.personal.security.UserPrincipal;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final AuthenticationManager authenticationManager;
    private final CategoryLimitRepository limitRepository;

    @Transactional
    public AuthResponse register(RegisterRequest request) {
        if (userRepository.existsByUsername(request.getUsername())) {
            throw new BadRequestException("Username is already taken");
        }
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new BadRequestException("Email is already registered");
        }

        User user = User.builder()
                .username(request.getUsername())
                .email(request.getEmail())
                .password(passwordEncoder.encode(request.getPassword()))
                .displayName(request.getDisplayName() != null ? request.getDisplayName() : request.getUsername())
                .roles(Set.of("ROLE_USER"))
                .build();

        User saved = userRepository.save(user);

        for(Expense.Category category: Expense.Category.values()){
            CategoryLimit limit = CategoryLimit.builder()
                .owner(user)
                .category(category)
                .monthlyLimit(BigDecimal.ZERO)
                .build();
            limitRepository.save(limit);
        }

        UserPrincipal principal = new UserPrincipal(saved);
        String token = jwtService.generateToken(principal);

        return AuthResponse.builder()
                .token(token)
                .tokenType("Bearer")
                .userId(saved.getId())
                .username(saved.getUsername())
                .displayName(saved.getDisplayName())
                .build();
    }

    public AuthResponse login(LoginRequest request) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.getUsername(), request.getPassword())
        );

        User user = userRepository.findByUsername(request.getUsername())
                .orElseThrow(() -> new BadRequestException("Invalid username or password"));

                System.out.println("USER FOUND = " + user.getUsername());

        UserPrincipal principal = new UserPrincipal(user);
        String token = jwtService.generateToken(principal);

        return AuthResponse.builder()
                .token(token)
                .tokenType("Bearer")
                .userId(user.getId())
                .username(user.getUsername())
                .displayName(user.getDisplayName())
                .build();
    }
}