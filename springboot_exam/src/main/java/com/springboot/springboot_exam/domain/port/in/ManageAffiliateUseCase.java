package com.springboot.springboot_exam.domain.port.in;

import com.springboot.springboot_exam.domain.model.Affiliate;

import java.util.Optional;

/**
 * Input port (use case) for managing affiliates.
 * This defines what the application CAN DO with affiliates.
 */
public interface ManageAffiliateUseCase {

    /**
     * Register a new affiliate in the system
     */
    Affiliate registerAffiliate(Affiliate affiliate);

    /**
     * Update affiliate information
     */
    Affiliate updateAffiliate(Long id, Affiliate affiliate);

    /**
     * Find affiliate by ID
     */
    Optional<Affiliate> findAffiliateById(Long id);

    /**
     * Find affiliate by document
     */
    Optional<Affiliate> findAffiliateByDocument(String document);
}

