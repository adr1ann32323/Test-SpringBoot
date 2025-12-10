package com.springboot.springboot_exam.infrastructure.adapter.out.persistence.repository;

import com.springboot.springboot_exam.infrastructure.adapter.out.persistence.entity.AffiliateEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * Spring Data JPA Repository for AffiliateEntity
 */
@Repository
public interface JpaAffiliateRepository extends JpaRepository<AffiliateEntity, Long> {

    Optional<AffiliateEntity> findByDocument(String document);

    boolean existsByDocument(String document);
}

