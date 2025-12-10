package com.springboot.springboot_exam.infrastructure.adapter.out.external.client;

import com.springboot.springboot_exam.domain.exception.DomainException;
import com.springboot.springboot_exam.domain.model.RiskEvaluation;
import com.springboot.springboot_exam.domain.model.RiskLevel;
import com.springboot.springboot_exam.domain.port.out.RiskCentralPort;
import com.springboot.springboot_exam.infrastructure.adapter.out.external.dto.RiskEvaluationRequest;
import com.springboot.springboot_exam.infrastructure.adapter.out.external.dto.RiskEvaluationResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

/**
 * REST client adapter implementing RiskCentralPort (output port).
 * This calls the external risk-central-mock-service.
 */
@Component
@RequiredArgsConstructor
@Slf4j
public class RiskCentralRestClient implements RiskCentralPort {

    private final RestTemplate restTemplate;

    @Value("${risk-central.url:http://localhost:8081/risk-evaluation}")
    private String riskCentralUrl;

    @Override
    public RiskEvaluation evaluateRisk(String document, Double amount, Integer term) {
        log.info("Calling risk central service for document: {}", document);

        try {
            // Prepare request
            RiskEvaluationRequest request = new RiskEvaluationRequest(document, amount, term);

            // Call external service
            RiskEvaluationResponse response = restTemplate.postForObject(
                riskCentralUrl,
                request,
                RiskEvaluationResponse.class
            );

            if (response == null) {
                throw new DomainException("Risk central service returned null response");
            }

            log.info("Risk evaluation received - Score: {}, Level: {}",
                    response.getScore(), response.getRiskLevel());

            // Convert response to domain model
            RiskLevel riskLevel = mapRiskLevel(response.getRiskLevel());

            return new RiskEvaluation(
                document,
                response.getScore(),
                riskLevel,
                response.getDetail()
            );

        } catch (Exception e) {
            log.error("Error calling risk central service: {}", e.getMessage());
            throw new DomainException("Failed to evaluate risk from external service: " + e.getMessage(), e);
        }
    }

    private RiskLevel mapRiskLevel(String riskLevel) {
        return switch (riskLevel.toUpperCase()) {
            case "LOW", "LOW_RISK" -> RiskLevel.LOW;
            case "MEDIUM", "MEDIUM_RISK" -> RiskLevel.MEDIUM;
            case "HIGH", "HIGH_RISK" -> RiskLevel.HIGH;
            default -> throw new DomainException("Unknown risk level: " + riskLevel);
        };
    }
}

