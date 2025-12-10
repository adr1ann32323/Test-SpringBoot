package com.springboot.springboot_exam.infrastructure.adapter.out.persistence.adapter;

import com.springboot.springboot_exam.domain.model.CreditApplication;
import com.springboot.springboot_exam.domain.model.CreditApplicationStatus;
import com.springboot.springboot_exam.domain.port.out.CreditApplicationRepositoryPort;
import com.springboot.springboot_exam.infrastructure.adapter.out.persistence.entity.CreditApplicationEntity;
import com.springboot.springboot_exam.infrastructure.adapter.out.persistence.entity.CreditApplicationStatusEntity;
import com.springboot.springboot_exam.infrastructure.adapter.out.persistence.mapper.CreditApplicationPersistenceMapper;
import com.springboot.springboot_exam.infrastructure.adapter.out.persistence.repository.JpaCreditApplicationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * JPA adapter implementing CreditApplicationRepositoryPort (output port).
 * This is the bridge between domain and JPA persistence.
 */
@Component
@RequiredArgsConstructor
public class CreditApplicationJpaAdapter implements CreditApplicationRepositoryPort {

    private final JpaCreditApplicationRepository jpaRepository;
    private final CreditApplicationPersistenceMapper mapper;

    @Override
    public CreditApplication save(CreditApplication application) {
        CreditApplicationEntity entity = mapper.toEntity(application);

        // CRITICAL FIX: If there's a RiskEvaluation, ensure bidirectional relationship is set
        if (entity.getRiskEvaluation() != null) {
            entity.getRiskEvaluation().setCreditApplication(entity);
        }

        CreditApplicationEntity savedEntity = jpaRepository.save(entity);
        return mapper.toDomain(savedEntity);
    }

    @Override
    public Optional<CreditApplication> findById(Long id) {
        return jpaRepository.findByIdWithDetails(id)
                .map(mapper::toDomain);
    }

    @Override
    public List<CreditApplication> findByAffiliateId(Long affiliateId) {
        return jpaRepository.findByAffiliateId(affiliateId).stream()
                .map(mapper::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public List<CreditApplication> findByStatus(CreditApplicationStatus status) {
        CreditApplicationStatusEntity entityStatus = CreditApplicationStatusEntity.valueOf(status.name());
        return jpaRepository.findByStatus(entityStatus).stream()
                .map(mapper::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public List<CreditApplication> findAll() {
        return jpaRepository.findAllWithDetails().stream()
                .map(mapper::toDomain)
                .collect(Collectors.toList());
    }
}

