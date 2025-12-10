package com.springboot.riskcentralmock.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO for risk evaluation request
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class RiskEvaluationRequest {
    private String document;
    private Double amount;
    private Integer term;
}

