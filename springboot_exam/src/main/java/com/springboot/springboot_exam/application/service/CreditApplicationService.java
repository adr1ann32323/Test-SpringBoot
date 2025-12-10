package com.springboot.springboot_exam.application.service;

import com.springboot.springboot_exam.domain.exception.BusinessRuleException;
import com.springboot.springboot_exam.domain.model.Affiliate;
import com.springboot.springboot_exam.domain.model.CreditApplication;
import com.springboot.springboot_exam.domain.model.CreditApplicationStatus;
import com.springboot.springboot_exam.domain.port.in.ManageCreditApplicationUseCase;
import com.springboot.springboot_exam.domain.port.out.AffiliateRepositoryPort;
import com.springboot.springboot_exam.domain.port.out.CreditApplicationRepositoryPort;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

/**
 * Application service implementing credit application management use case.
 * This orchestrates business logic for credit application operations.
 */
@Service
@RequiredArgsConstructor
@Slf4j
@Transactional
public class CreditApplicationService implements ManageCreditApplicationUseCase {

    private final CreditApplicationRepositoryPort applicationRepository;
    private final AffiliateRepositoryPort affiliateRepository;

    @Override
    public CreditApplication registerCreditApplication(CreditApplication application) {
        log.info("Registering new credit application for affiliate ID: {}",
                application.getAffiliate().getId());

        // Validate affiliate exists
        Affiliate affiliate = affiliateRepository.findById(application.getAffiliate().getId())
                .orElseThrow(() -> new BusinessRuleException("Affiliate not found"));

        // Business rule: Affiliate must be ACTIVE to request credit
        if (!affiliate.canRequestCredit()) {
            log.error("Affiliate {} is not ACTIVE", affiliate.getDocument());
            throw new BusinessRuleException("Affiliate must be ACTIVE to request credit");
        }

        // Set initial values
        application.setAffiliate(affiliate);
        application.setApplicationDate(LocalDate.now());
        application.setStatus(CreditApplicationStatus.PENDING);

        CreditApplication savedApplication = applicationRepository.save(application);
        log.info("Credit application registered successfully with ID: {}", savedApplication.getId());
        return savedApplication;
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<CreditApplication> findCreditApplicationById(Long id) {
        log.debug("Finding credit application by ID: {}", id);
        return applicationRepository.findById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<CreditApplication> findApplicationsByAffiliateId(Long affiliateId) {
        log.debug("Finding all applications for affiliate ID: {}", affiliateId);
        return applicationRepository.findByAffiliateId(affiliateId);
    }

    @Override
    @Transactional(readOnly = true)
    public List<CreditApplication> findPendingApplications() {
        log.debug("Finding all pending applications");
        return applicationRepository.findByStatus(CreditApplicationStatus.PENDING);
    }

    @Override
    @Transactional(readOnly = true)
    public List<CreditApplication> findAllApplications() {
        log.debug("Finding all applications");
        return applicationRepository.findAll();
    }
}

