package com.springboot.springboot_exam.domain.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;

/**
 * Domain model representing a Credit Application.
 * This is a pure POJO without framework dependencies.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class CreditApplication {

    private Long id;
    private Affiliate affiliate;
    private BigDecimal requestedAmount;
    private Integer term; // Term in months
    private BigDecimal proposedRate; // Interest rate
    private LocalDate applicationDate;
    private CreditApplicationStatus status;
    private RiskEvaluation riskEvaluation;

    // Constructor for new applications
    public CreditApplication(Affiliate affiliate, BigDecimal requestedAmount,
                            Integer term, BigDecimal proposedRate) {
        this.affiliate = affiliate;
        this.requestedAmount = requestedAmount;
        this.term = term;
        this.proposedRate = proposedRate;
        this.applicationDate = LocalDate.now();
        this.status = CreditApplicationStatus.PENDING;
    }

    // Business method: Calculate monthly payment
    public BigDecimal calculateMonthlyPayment() {
        if (requestedAmount == null || term == null || term == 0 || proposedRate == null) {
            return BigDecimal.ZERO;
        }

        // Simple calculation: (amount * (1 + rate)) / term
        BigDecimal totalAmount = requestedAmount.multiply(
            BigDecimal.ONE.add(proposedRate.divide(BigDecimal.valueOf(100), 4, RoundingMode.HALF_UP))
        );
        return totalAmount.divide(BigDecimal.valueOf(term), 2, RoundingMode.HALF_UP);
    }

    // Business method: Calculate payment to income ratio
    public BigDecimal calculatePaymentToIncomeRatio() {
        if (affiliate == null || affiliate.getSalary() == null ||
            affiliate.getSalary().compareTo(BigDecimal.ZERO) == 0) {
            return BigDecimal.ZERO;
        }

        BigDecimal monthlyPayment = calculateMonthlyPayment();
        return monthlyPayment.divide(affiliate.getSalary(), 4, RoundingMode.HALF_UP)
                            .multiply(BigDecimal.valueOf(100));
    }

    // Business method: Approve application
    public void approve() {
        this.status = CreditApplicationStatus.APPROVED;
    }

    // Business method: Reject application
    public void reject() {
        this.status = CreditApplicationStatus.REJECTED;
    }

    // Business method: Check if application is pending
    public boolean isPending() {
        return this.status == CreditApplicationStatus.PENDING;
    }
}

