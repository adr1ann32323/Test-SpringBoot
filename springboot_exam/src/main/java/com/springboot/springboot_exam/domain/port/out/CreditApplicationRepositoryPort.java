package com.springboot.springboot_exam.domain.port.out;

import com.springboot.springboot_exam.domain.model.CreditApplication;
import com.springboot.springboot_exam.domain.model.CreditApplicationStatus;

import java.util.List;
import java.util.Optional;

/**
 * Output port for credit application persistence operations.
 * This will be implemented by JPA adapter in infrastructure layer.
 */
public interface CreditApplicationRepositoryPort {

    CreditApplication save(CreditApplication application);

    Optional<CreditApplication> findById(Long id);

    List<CreditApplication> findByAffiliateId(Long affiliateId);

    List<CreditApplication> findByStatus(CreditApplicationStatus status);

    List<CreditApplication> findAll();
}

