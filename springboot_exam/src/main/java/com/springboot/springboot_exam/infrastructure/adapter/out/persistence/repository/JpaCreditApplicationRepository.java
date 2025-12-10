package com.springboot.springboot_exam.infrastructure.adapter.out.persistence.repository;

import com.springboot.springboot_exam.infrastructure.adapter.out.persistence.entity.CreditApplicationEntity;
import com.springboot.springboot_exam.infrastructure.adapter.out.persistence.entity.CreditApplicationStatusEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Spring Data JPA Repository for CreditApplicationEntity
 */
@Repository
public interface JpaCreditApplicationRepository extends JpaRepository<CreditApplicationEntity, Long> {

    List<CreditApplicationEntity> findByAffiliateId(Long affiliateId);

    List<CreditApplicationEntity> findByStatus(CreditApplicationStatusEntity status);

    // Use EntityGraph to avoid N+1 problem when loading applications with affiliate and risk evaluation
    @Query("SELECT ca FROM CreditApplicationEntity ca " +
           "LEFT JOIN FETCH ca.affiliate " +
           "LEFT JOIN FETCH ca.riskEvaluation " +
           "WHERE ca.id = :id")
    Optional<CreditApplicationEntity> findByIdWithDetails(@Param("id") Long id);

    @Query("SELECT ca FROM CreditApplicationEntity ca " +
           "LEFT JOIN FETCH ca.affiliate " +
           "LEFT JOIN FETCH ca.riskEvaluation")
    List<CreditApplicationEntity> findAllWithDetails();
}

