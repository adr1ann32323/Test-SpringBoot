package com.springboot.springboot_exam.domain.port.out;

import com.springboot.springboot_exam.domain.model.RiskEvaluation;

import java.util.Optional;

/**
 * Output port for risk evaluation persistence operations.
 * This will be implemented by JPA adapter in infrastructure layer.
 */
public interface RiskEvaluationRepositoryPort {

    RiskEvaluation save(RiskEvaluation riskEvaluation);

    Optional<RiskEvaluation> findById(Long id);

    Optional<RiskEvaluation> findByCreditApplicationId(Long creditApplicationId);
}

