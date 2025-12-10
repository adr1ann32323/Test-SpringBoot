package com.springboot.springboot_exam.domain.port.in;

import com.springboot.springboot_exam.domain.model.User;

/**
 * Input port (use case) for authentication operations.
 */
public interface AuthenticationUseCase {

    /**
     * Register a new user in the system
     */
    User register(User user);

    /**
     * Authenticate user and generate token
     */
    String login(String username, String password);

    /**
     * Find user by username
     */
    User findByUsername(String username);
}

