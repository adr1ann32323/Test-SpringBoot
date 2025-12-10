package com.springboot.springboot_exam.infrastructure.adapter.in.rest.dto.application;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO for risk evaluation in credit application response
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class RiskEvaluationResponse {
    private Long id;
    private String document;
    private Integer score;
    private String riskLevel;
    private String detail;
}

