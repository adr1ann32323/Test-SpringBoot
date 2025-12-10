package com.springboot.springboot_exam.application.service;

import com.springboot.springboot_exam.domain.exception.BusinessRuleException;
import com.springboot.springboot_exam.domain.exception.EntityNotFoundException;
import com.springboot.springboot_exam.domain.model.Affiliate;
import com.springboot.springboot_exam.domain.model.CreditApplication;
import com.springboot.springboot_exam.domain.model.RiskEvaluation;
import com.springboot.springboot_exam.domain.port.in.EvaluateCreditApplicationUseCase;
import com.springboot.springboot_exam.domain.port.out.CreditApplicationRepositoryPort;
import com.springboot.springboot_exam.domain.port.out.RiskCentralPort;
import com.springboot.springboot_exam.domain.port.out.RiskEvaluationRepositoryPort;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

/**
 * Application service implementing credit application evaluation use case.
 * This is the CORE business logic that orchestrates:
 * 1. Validation of affiliate status and seniority
 * 2. Call to external risk central service
 * 3. Internal policy validation
 * 4. Approval or rejection decision
 */
@Service
@RequiredArgsConstructor
@Slf4j
@Transactional
public class CreditEvaluationService implements EvaluateCreditApplicationUseCase {

    private final CreditApplicationRepositoryPort applicationRepository;
    private final RiskEvaluationRepositoryPort riskEvaluationRepository;
    private final RiskCentralPort riskCentralPort;

    // Business policy constants
    private static final int MINIMUM_SENIORITY_MONTHS = 6;
    private static final int SALARY_MULTIPLIER = 10; // Max credit = salary * 10
    private static final BigDecimal MAX_PAYMENT_TO_INCOME_RATIO = BigDecimal.valueOf(40); // 40%

    @Override
    public CreditApplication evaluateApplication(Long applicationId) {
        log.info("Starting evaluation for credit application ID: {}", applicationId);

        // 1. Load application
        CreditApplication application = applicationRepository.findById(applicationId)
                .orElseThrow(() -> new EntityNotFoundException("CreditApplication", applicationId));

        // Verify application is PENDING
        if (!application.isPending()) {
            throw new BusinessRuleException("Application is not in PENDING status");
        }

        Affiliate affiliate = application.getAffiliate();

        try {
            // 2. Validate affiliate is ACTIVE
            if (!affiliate.canRequestCredit()) {
                rejectApplication(application, "Affiliate is not ACTIVE");
                return applicationRepository.save(application);
            }

            // 3. Validate minimum seniority
            if (!affiliate.hasMinimumSeniority(MINIMUM_SENIORITY_MONTHS)) {
                rejectApplication(application,
                    "Affiliate does not meet minimum seniority requirement of " + MINIMUM_SENIORITY_MONTHS + " months");
                return applicationRepository.save(application);
            }

            // 4. Call external risk central service
            log.info("Calling risk central service for document: {}", affiliate.getDocument());
            RiskEvaluation riskEvaluation = riskCentralPort.evaluateRisk(
                affiliate.getDocument(),
                application.getRequestedAmount().doubleValue(),
                application.getTerm()
            );

            log.info("Risk evaluation received - Score: {}, Level: {}",
                    riskEvaluation.getScore(), riskEvaluation.getRiskLevel());

            // Set bidirectional relationship
            riskEvaluation.setCreditApplication(application);
            application.setRiskEvaluation(riskEvaluation);

            // 5. Validate risk level is acceptable
            if (riskEvaluation.isHighRisk()) {
                rejectApplication(application, "High risk level - Score: " + riskEvaluation.getScore());
                // Save application with cascade to save risk evaluation
                return applicationRepository.save(application);
            }

            // 6. Validate maximum credit amount based on salary
            BigDecimal maxCreditAmount = affiliate.calculateMaxCreditAmount(SALARY_MULTIPLIER);
            if (application.getRequestedAmount().compareTo(maxCreditAmount) > 0) {
                rejectApplication(application,
                    "Requested amount exceeds maximum allowed (" + maxCreditAmount + ") based on salary");
                return applicationRepository.save(application);
            }

            // 7. Validate payment to income ratio
            BigDecimal paymentToIncomeRatio = application.calculatePaymentToIncomeRatio();
            if (paymentToIncomeRatio.compareTo(MAX_PAYMENT_TO_INCOME_RATIO) > 0) {
                rejectApplication(application,
                    "Payment to income ratio (" + paymentToIncomeRatio + "%) exceeds maximum allowed ("
                    + MAX_PAYMENT_TO_INCOME_RATIO + "%)");
                return applicationRepository.save(application);
            }

            // 8. All validations passed - APPROVE
            approveApplication(application);

        } catch (Exception e) {
            log.error("Error during evaluation of application {}: {}", applicationId, e.getMessage());
            rejectApplication(application, "Evaluation error: " + e.getMessage());
        }

        return applicationRepository.save(application);
    }

    private void approveApplication(CreditApplication application) {
        application.approve();
        log.info("Credit application {} APPROVED", application.getId());
    }

    private void rejectApplication(CreditApplication application, String reason) {
        application.reject();
        log.warn("Credit application {} REJECTED - Reason: {}", application.getId(), reason);
    }
}

