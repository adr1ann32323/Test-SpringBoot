package com.springboot.riskcentralmock.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO for risk evaluation response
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

