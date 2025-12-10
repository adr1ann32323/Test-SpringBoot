package com.springboot.springboot_exam.application.service;

import com.springboot.springboot_exam.domain.exception.BusinessRuleException;
import com.springboot.springboot_exam.domain.exception.EntityNotFoundException;
import com.springboot.springboot_exam.domain.model.User;
import com.springboot.springboot_exam.domain.port.in.AuthenticationUseCase;
import com.springboot.springboot_exam.domain.port.out.UserRepositoryPort;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Application service implementing authentication use case.
 * Password encryption and JWT generation will be handled by infrastructure layer.
 */
@Service
@RequiredArgsConstructor
@Slf4j
@Transactional
public class AuthenticationService implements AuthenticationUseCase {

    private final UserRepositoryPort userRepository;

    @Override
    public User register(User user) {
        log.info("Registering new user: {}", user.getUsername());

        // Business rule: Username must be unique
        if (userRepository.existsByUsername(user.getUsername())) {
            throw new BusinessRuleException("Username already exists: " + user.getUsername());
        }

        // Business rule: Email must be unique
        if (userRepository.existsByEmail(user.getEmail())) {
            throw new BusinessRuleException("Email already registered: " + user.getEmail());
        }

        // Note: Password will be encrypted in infrastructure layer
        User savedUser = userRepository.save(user);
        log.info("User registered successfully: {}", savedUser.getUsername());
        return savedUser;
    }

    @Override
    public String login(String username, String password) {
        log.info("Login attempt for user: {}", username);

        // Authentication logic will be handled by Spring Security in infrastructure layer
        // This method signature is here for completeness but actual JWT generation
        // happens in the security configuration

        throw new UnsupportedOperationException(
            "Login is handled by Spring Security JWT authentication filter");
    }

    @Override
    @Transactional(readOnly = true)
    public User findByUsername(String username) {
        log.debug("Finding user by username: {}", username);
        return userRepository.findByUsername(username)
                .orElseThrow(() -> new EntityNotFoundException("User not found: " + username));
    }
}

