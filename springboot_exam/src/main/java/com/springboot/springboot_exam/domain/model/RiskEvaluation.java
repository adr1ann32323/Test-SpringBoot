package com.springboot.springboot_exam.domain.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Domain model representing a Risk Evaluation result.
 * This is obtained from an external risk central service.
 * This is a pure POJO without framework dependencies.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class RiskEvaluation {

    private Long id;
    private String document; // Affiliate document
    private Integer score; // Credit score (300-950)
    private RiskLevel riskLevel;
    private String detail; // Evaluation detail/reason
    private CreditApplication creditApplication;

    // Constructor for external service response
    public RiskEvaluation(String document, Integer score, RiskLevel riskLevel, String detail) {
        this.document = document;
        this.score = score;
        this.riskLevel = riskLevel;
        this.detail = detail;
    }

    // Business method: Check if risk is acceptable
    public boolean isAcceptableRisk() {
        return this.riskLevel == RiskLevel.LOW || this.riskLevel == RiskLevel.MEDIUM;
    }

    // Business method: Check if risk is high
    public boolean isHighRisk() {
        return this.riskLevel == RiskLevel.HIGH;
    }
}

