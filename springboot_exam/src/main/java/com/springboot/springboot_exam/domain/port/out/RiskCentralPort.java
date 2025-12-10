package com.springboot.springboot_exam.domain.port.out;

import com.springboot.springboot_exam.domain.model.RiskEvaluation;

/**
 * Output port for calling external Risk Central service.
 * This will be implemented by REST client adapter in infrastructure layer.
 */
public interface RiskCentralPort {

    /**
     * Request risk evaluation from external service
     *
     * @param document Affiliate document
     * @param amount Requested credit amount
     * @param term Credit term in months
     * @return Risk evaluation with score and risk level
     */
    RiskEvaluation evaluateRisk(String document, Double amount, Integer term);
}

