package com.springboot.springboot_exam.domain.port.in;

import com.springboot.springboot_exam.domain.model.CreditApplication;

import java.util.List;
import java.util.Optional;

/**
 * Input port (use case) for managing credit applications.
 * This defines what the application CAN DO with credit applications.
 */
public interface ManageCreditApplicationUseCase {

    /**
     * Register a new credit application
     */
    CreditApplication registerCreditApplication(CreditApplication application);

    /**
     * Find credit application by ID
     */
    Optional<CreditApplication> findCreditApplicationById(Long id);

    /**
     * Find all applications by affiliate ID
     */
    List<CreditApplication> findApplicationsByAffiliateId(Long affiliateId);

    /**
     * Find all pending applications
     */
    List<CreditApplication> findPendingApplications();

    /**
     * Find all applications
     */
    List<CreditApplication> findAllApplications();
}

