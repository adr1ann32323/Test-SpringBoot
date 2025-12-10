package com.springboot.springboot_exam.infrastructure.adapter.out.persistence.repository;

import com.springboot.springboot_exam.infrastructure.adapter.out.persistence.entity.RiskEvaluationEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * Spring Data JPA Repository for RiskEvaluationEntity
 */
@Repository
public interface JpaRiskEvaluationRepository extends JpaRepository<RiskEvaluationEntity, Long> {

    Optional<RiskEvaluationEntity> findByCreditApplicationId(Long creditApplicationId);
}

