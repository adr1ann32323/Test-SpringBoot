package com.springboot.riskcentralmock.controller;

import com.springboot.riskcentralmock.dto.RiskEvaluationRequest;
import com.springboot.riskcentralmock.dto.RiskEvaluationResponse;
import com.springboot.riskcentralmock.service.RiskEvaluationService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * REST Controller for risk evaluation endpoint.
 * This simulates an external risk central service.
 */
@RestController
@RequestMapping
@RequiredArgsConstructor
@Slf4j
public class RiskEvaluationController {

    private final RiskEvaluationService riskEvaluationService;

    @PostMapping("/risk-evaluation")
    public ResponseEntity<RiskEvaluationResponse> evaluateRisk(
            @RequestBody RiskEvaluationRequest request) {

        log.info("Received risk evaluation request for document: {}", request.getDocument());

        // Validate request
        if (request.getDocument() == null || request.getDocument().isBlank()) {
            return ResponseEntity.badRequest().build();
        }

        // Evaluate risk
        RiskEvaluationResponse response = riskEvaluationService.evaluateRisk(request);

        return ResponseEntity.ok(response);
    }

    @GetMapping("/health")
    public ResponseEntity<String> health() {
        return ResponseEntity.ok("Risk Central Mock Service is UP");
    }
}

