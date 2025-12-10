package com.springboot.springboot_exam.application.service;

import com.springboot.springboot_exam.domain.exception.BusinessRuleException;
import com.springboot.springboot_exam.domain.exception.EntityNotFoundException;
import com.springboot.springboot_exam.domain.model.Affiliate;
import com.springboot.springboot_exam.domain.port.in.ManageAffiliateUseCase;
import com.springboot.springboot_exam.domain.port.out.AffiliateRepositoryPort;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.Optional;

/**
 * Application service implementing affiliate management use case.
 * This orchestrates business logic for affiliate operations.
 */
@Service
@RequiredArgsConstructor
@Slf4j
@Transactional
public class AffiliateService implements ManageAffiliateUseCase {

    private final AffiliateRepositoryPort affiliateRepository;

    @Override
    public Affiliate registerAffiliate(Affiliate affiliate) {
        log.info("Registering new affiliate with document: {}", affiliate.getDocument());

        // Business rule: Document must be unique
        if (affiliateRepository.existsByDocument(affiliate.getDocument())) {
            log.error("Affiliate with document {} already exists", affiliate.getDocument());
            throw new BusinessRuleException("Affiliate with document " + affiliate.getDocument() + " already exists");
        }

        // Business rule: Salary must be greater than zero
        if (affiliate.getSalary() == null || affiliate.getSalary().compareTo(BigDecimal.ZERO) <= 0) {
            log.error("Invalid salary for affiliate: {}", affiliate.getSalary());
            throw new BusinessRuleException("Salary must be greater than zero");
        }

        Affiliate savedAffiliate = affiliateRepository.save(affiliate);
        log.info("Affiliate registered successfully with ID: {}", savedAffiliate.getId());
        return savedAffiliate;
    }

    @Override
    public Affiliate updateAffiliate(Long id, Affiliate affiliate) {
        log.info("Updating affiliate with ID: {}", id);

        Affiliate existingAffiliate = affiliateRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Affiliate", id));

        // Update fields
        existingAffiliate.setName(affiliate.getName());
        existingAffiliate.setSalary(affiliate.getSalary());
        existingAffiliate.setStatus(affiliate.getStatus());

        // Business rule: Salary must be greater than zero
        if (existingAffiliate.getSalary().compareTo(BigDecimal.ZERO) <= 0) {
            throw new BusinessRuleException("Salary must be greater than zero");
        }

        Affiliate updatedAffiliate = affiliateRepository.save(existingAffiliate);
        log.info("Affiliate updated successfully: {}", updatedAffiliate.getId());
        return updatedAffiliate;
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Affiliate> findAffiliateById(Long id) {
        log.debug("Finding affiliate by ID: {}", id);
        return affiliateRepository.findById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Affiliate> findAffiliateByDocument(String document) {
        log.debug("Finding affiliate by document: {}", document);
        return affiliateRepository.findByDocument(document);
    }
}

