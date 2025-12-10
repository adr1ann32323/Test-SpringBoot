package com.springboot.springboot_exam.domain.port.in;

import com.springboot.springboot_exam.domain.model.CreditApplication;

/**
 * Input port (use case) for evaluating credit applications.
 * This is the CORE business logic that orchestrates:
 * 1. Call risk central service
 * 2. Apply internal policies
 * 3. Approve or reject the application
 */
public interface EvaluateCreditApplicationUseCase {

    /**
     * Evaluate a credit application
     * This process:
     * - Validates affiliate is ACTIVE
     * - Checks minimum seniority
     * - Calls external risk service
     * - Validates payment to income ratio
     * - Validates maximum credit amount
     * - Approves or rejects the application
     *
     * @param applicationId ID of the application to evaluate
     * @return The evaluated application
     */
    CreditApplication evaluateApplication(Long applicationId);
}

