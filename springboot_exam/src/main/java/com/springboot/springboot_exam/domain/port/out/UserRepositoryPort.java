package com.springboot.springboot_exam.domain.port.out;

import com.springboot.springboot_exam.domain.model.User;

import java.util.Optional;

/**
 * Output port for user persistence operations.
 * This will be implemented by JPA adapter in infrastructure layer.
 */
public interface UserRepositoryPort {

    User save(User user);

    Optional<User> findById(Long id);

    Optional<User> findByUsername(String username);

    boolean existsByUsername(String username);

    boolean existsByEmail(String email);
}

