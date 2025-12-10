package com.springboot.springboot_exam.infrastructure.adapter.out.external.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO for Risk Evaluation Response from external service
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class RiskEvaluationResponse {
    private String document;
    private Integer score;
    private String riskLevel;
    private String detail;
}

