package com.springboot.springboot_exam.infrastructure.adapter.in.rest.dto.application;

import com.springboot.springboot_exam.infrastructure.adapter.in.rest.dto.affiliate.AffiliateResponse;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * DTO for credit application response
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class CreditApplicationResponse {
    private Long id;
    private AffiliateResponse affiliate;
    private BigDecimal requestedAmount;
    private Integer term;
    private BigDecimal proposedRate;
    private LocalDate applicationDate;
    private String status;
    private RiskEvaluationResponse riskEvaluation;
}

