package com.springboot.springboot_exam.infrastructure.adapter.in.rest.controller;

import com.springboot.springboot_exam.domain.exception.BusinessRuleException;
import com.springboot.springboot_exam.domain.model.Affiliate;
import com.springboot.springboot_exam.domain.model.Role;
import com.springboot.springboot_exam.domain.model.User;
import com.springboot.springboot_exam.domain.port.in.AuthenticationUseCase;
import com.springboot.springboot_exam.domain.port.out.AffiliateRepositoryPort;
import com.springboot.springboot_exam.infrastructure.adapter.in.rest.dto.auth.AuthResponse;
import com.springboot.springboot_exam.infrastructure.adapter.in.rest.dto.auth.LoginRequest;
import com.springboot.springboot_exam.infrastructure.adapter.in.rest.dto.auth.RegisterRequest;
import com.springboot.springboot_exam.infrastructure.security.service.JwtService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.HashSet;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * REST Controller for authentication endpoints (register and login).
 * Public endpoints - no authentication required.
 */
@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
@Slf4j
@Tag(name = "Authentication", description = "Authentication management endpoints")
public class AuthController {

    private final AuthenticationUseCase authenticationUseCase;
    private final AffiliateRepositoryPort affiliateRepository;
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;
    private final UserDetailsService userDetailsService;
    private final PasswordEncoder passwordEncoder;

    @PostMapping("/register")
    @Operation(summary = "Register a new user")
    public ResponseEntity<AuthResponse> register(@Valid @RequestBody RegisterRequest request) {
        log.info("Register request received for username: {}", request.getUsername());

        // Parse roles from strings
        Set<Role> roles = new HashSet<>();
        if (request.getRoles() == null || request.getRoles().isEmpty()) {
            // Default role: AFFILIATE
            roles.add(Role.ROLE_AFFILIATE);
        } else {
            roles = request.getRoles().stream()
                    .map(role -> Role.valueOf(role.toUpperCase()))
                    .collect(Collectors.toSet());
        }

        // Get affiliate if provided
        Affiliate affiliate = null;
        if (request.getAffiliateId() != null) {
            affiliate = affiliateRepository.findById(request.getAffiliateId())
                    .orElseThrow(() -> new BusinessRuleException("Affiliate not found with ID: " + request.getAffiliateId()));
        }

        // Create user
        User user = new User(
                request.getUsername(),
                passwordEncoder.encode(request.getPassword()),
                request.getEmail(),
                roles
        );
        user.setAffiliate(affiliate);

        // Register user
        User registeredUser = authenticationUseCase.register(user);

        // Generate JWT token
        UserDetails userDetails = userDetailsService.loadUserByUsername(registeredUser.getUsername());
        String token = jwtService.generateToken(userDetails);

        log.info("User registered successfully: {}", registeredUser.getUsername());
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new AuthResponse(token, registeredUser.getUsername()));
    }

    @PostMapping("/login")
    @Operation(summary = "Authenticate user and get JWT token")
    public ResponseEntity<AuthResponse> login(@Valid @RequestBody LoginRequest request) {
        log.info("Login request received for username: {}", request.getUsername());

        // Authenticate user
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.getUsername(), request.getPassword())
        );

        // Load user details
        UserDetails userDetails = userDetailsService.loadUserByUsername(request.getUsername());

        // Generate JWT token
        String token = jwtService.generateToken(userDetails);

        log.info("User authenticated successfully: {}", request.getUsername());
        return ResponseEntity.ok(new AuthResponse(token, request.getUsername()));
    }
}

