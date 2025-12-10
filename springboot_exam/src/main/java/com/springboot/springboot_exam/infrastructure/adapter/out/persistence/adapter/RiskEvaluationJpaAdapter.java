package com.springboot.springboot_exam.infrastructure.adapter.out.persistence.adapter;

import com.springboot.springboot_exam.domain.model.RiskEvaluation;
import com.springboot.springboot_exam.domain.port.out.RiskEvaluationRepositoryPort;
import com.springboot.springboot_exam.infrastructure.adapter.out.persistence.entity.RiskEvaluationEntity;
import com.springboot.springboot_exam.infrastructure.adapter.out.persistence.mapper.RiskEvaluationPersistenceMapper;
import com.springboot.springboot_exam.infrastructure.adapter.out.persistence.repository.JpaRiskEvaluationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Optional;

/**
 * JPA adapter implementing RiskEvaluationRepositoryPort (output port).
 * This is the bridge between domain and JPA persistence.
 */
@Component
@RequiredArgsConstructor
public class RiskEvaluationJpaAdapter implements RiskEvaluationRepositoryPort {

    private final JpaRiskEvaluationRepository jpaRepository;
    private final RiskEvaluationPersistenceMapper mapper;

    @Override
    public RiskEvaluation save(RiskEvaluation riskEvaluation) {
        RiskEvaluationEntity entity = mapper.toEntity(riskEvaluation);
        RiskEvaluationEntity savedEntity = jpaRepository.save(entity);
        return mapper.toDomain(savedEntity);
    }

    @Override
    public Optional<RiskEvaluation> findById(Long id) {
        return jpaRepository.findById(id)
                .map(mapper::toDomain);
    }

    @Override
    public Optional<RiskEvaluation> findByCreditApplicationId(Long creditApplicationId) {
        return jpaRepository.findByCreditApplicationId(creditApplicationId)
                .map(mapper::toDomain);
    }
}

