package com.springboot.springboot_exam.infrastructure.adapter.out.persistence.adapter;

import com.springboot.springboot_exam.domain.model.User;
import com.springboot.springboot_exam.domain.port.out.UserRepositoryPort;
import com.springboot.springboot_exam.infrastructure.adapter.out.persistence.entity.UserEntity;
import com.springboot.springboot_exam.infrastructure.adapter.out.persistence.mapper.UserPersistenceMapper;
import com.springboot.springboot_exam.infrastructure.adapter.out.persistence.repository.JpaUserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Optional;

/**
 * JPA adapter implementing UserRepositoryPort (output port).
 * This is the bridge between domain and JPA persistence.
 */
@Component
@RequiredArgsConstructor
public class UserJpaAdapter implements UserRepositoryPort {

    private final JpaUserRepository jpaRepository;
    private final UserPersistenceMapper mapper;

    @Override
    public User save(User user) {
        UserEntity entity = mapper.toEntity(user);
        UserEntity savedEntity = jpaRepository.save(entity);
        return mapper.toDomain(savedEntity);
    }

    @Override
    public Optional<User> findById(Long id) {
        return jpaRepository.findById(id)
                .map(mapper::toDomain);
    }

    @Override
    public Optional<User> findByUsername(String username) {
        return jpaRepository.findByUsername(username)
                .map(mapper::toDomain);
    }

    @Override
    public boolean existsByUsername(String username) {
        return jpaRepository.existsByUsername(username);
    }

    @Override
    public boolean existsByEmail(String email) {
        return jpaRepository.existsByEmail(email);
    }
}

