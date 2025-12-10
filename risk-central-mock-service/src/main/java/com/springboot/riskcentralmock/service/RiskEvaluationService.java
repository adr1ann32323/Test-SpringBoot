package com.springboot.riskcentralmock.service;

import com.springboot.riskcentralmock.dto.RiskEvaluationRequest;
import com.springboot.riskcentralmock.dto.RiskEvaluationResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

/**
 * Service for risk evaluation.
 * Generates deterministic scores based on document hash.
 * Same document always returns the same score.
 */
@Service
@Slf4j
public class RiskEvaluationService {

    /**
     * Evaluate risk based on document.
     * The score is deterministic - same document always returns same score.
     *
     * Algorithm:
     * 1. Convert document to numeric seed using hash
     * 2. Generate score between 300-950 based on seed
     * 3. Classify risk level based on score
     */
    public RiskEvaluationResponse evaluateRisk(RiskEvaluationRequest request) {
        log.info("Evaluating risk for document: {}", request.getDocument());

        // Generate deterministic score from document
        int score = generateDeterministicScore(request.getDocument());

        // Classify risk level based on score
        String riskLevel = classifyRiskLevel(score);
        String detail = generateDetail(riskLevel, score);

        log.info("Risk evaluation result - Document: {}, Score: {}, Level: {}",
                request.getDocument(), score, riskLevel);

        return new RiskEvaluationResponse(
                request.getDocument(),
                score,
                riskLevel,
                detail
        );
    }

    /**
     * Generate deterministic score based on document hash.
     * Same document always produces same score.
     * Score range: 300-950
     */
    private int generateDeterministicScore(String document) {
        // Use hashCode as seed (deterministic for same input)
        int seed = Math.abs(document.hashCode());

        // Map seed to score range 300-950
        int scoreRange = 950 - 300 + 1; // 651
        int score = 300 + (seed % scoreRange);

        return score;
    }

    /**
     * Classify risk level based on score:
     * - 300-500: HIGH
     * - 501-700: MEDIUM
     * - 701-950: LOW
     */
    private String classifyRiskLevel(int score) {
        if (score <= 500) {
            return "HIGH";
        } else if (score <= 700) {
            return "MEDIUM";
        } else {
            return "LOW";
        }
    }

    /**
     * Generate detail message based on risk level
     */
    private String generateDetail(String riskLevel, int score) {
        return switch (riskLevel) {
            case "HIGH" -> "High credit risk detected. Score: " + score + ". History shows payment delays and defaults.";
            case "MEDIUM" -> "Moderate credit risk. Score: " + score + ". Acceptable credit history with some delays.";
            case "LOW" -> "Low credit risk. Score: " + score + ". Excellent payment history and financial stability.";
            default -> "Risk evaluation completed. Score: " + score;
        };
    }
}

