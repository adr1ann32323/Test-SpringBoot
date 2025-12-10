package com.springboot.springboot_exam.infrastructure.adapter.out.persistence.adapter;

import com.springboot.springboot_exam.domain.model.Affiliate;
import com.springboot.springboot_exam.domain.port.out.AffiliateRepositoryPort;
import com.springboot.springboot_exam.infrastructure.adapter.out.persistence.entity.AffiliateEntity;
import com.springboot.springboot_exam.infrastructure.adapter.out.persistence.mapper.AffiliatePersistenceMapper;
import com.springboot.springboot_exam.infrastructure.adapter.out.persistence.repository.JpaAffiliateRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Optional;

/**
 * JPA adapter implementing AffiliateRepositoryPort (output port).
 * This is the bridge between domain and JPA persistence.
 */
@Component
@RequiredArgsConstructor
public class AffiliateJpaAdapter implements AffiliateRepositoryPort {

    private final JpaAffiliateRepository jpaRepository;
    private final AffiliatePersistenceMapper mapper;

    @Override
    public Affiliate save(Affiliate affiliate) {
        AffiliateEntity entity = mapper.toEntity(affiliate);
        AffiliateEntity savedEntity = jpaRepository.save(entity);
        return mapper.toDomain(savedEntity);
    }

    @Override
    public Optional<Affiliate> findById(Long id) {
        return jpaRepository.findById(id)
                .map(mapper::toDomain);
    }

    @Override
    public Optional<Affiliate> findByDocument(String document) {
        return jpaRepository.findByDocument(document)
                .map(mapper::toDomain);
    }

    @Override
    public boolean existsByDocument(String document) {
        return jpaRepository.existsByDocument(document);
    }
}

