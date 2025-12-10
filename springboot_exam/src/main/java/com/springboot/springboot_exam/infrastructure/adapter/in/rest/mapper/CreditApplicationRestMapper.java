package com.springboot.springboot_exam.infrastructure.adapter.in.rest.mapper;

import com.springboot.springboot_exam.domain.model.Affiliate;
import com.springboot.springboot_exam.domain.model.CreditApplication;
import com.springboot.springboot_exam.domain.model.CreditApplicationStatus;
import com.springboot.springboot_exam.domain.model.RiskEvaluation;
import com.springboot.springboot_exam.domain.model.RiskLevel;
import com.springboot.springboot_exam.infrastructure.adapter.in.rest.dto.application.CreditApplicationRequest;
import com.springboot.springboot_exam.infrastructure.adapter.in.rest.dto.application.CreditApplicationResponse;
import com.springboot.springboot_exam.infrastructure.adapter.in.rest.dto.application.RiskEvaluationResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

/**
 * MapStruct mapper for CreditApplication DTOs
 */
@Mapper(componentModel = "spring", uses = {AffiliateRestMapper.class})
public interface CreditApplicationRestMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "affiliate", ignore = true) // Will be set manually from affiliateId
    @Mapping(target = "applicationDate", ignore = true)
    @Mapping(target = "status", ignore = true)
    @Mapping(target = "riskEvaluation", ignore = true)
    CreditApplication toDomain(CreditApplicationRequest request);

    CreditApplicationResponse toResponse(CreditApplication application);

    RiskEvaluationResponse toResponse(RiskEvaluation riskEvaluation);

    // Custom status mapping
    default String mapStatus(CreditApplicationStatus status) {
        return status != null ? status.name() : null;
    }

    default String mapRiskLevel(RiskLevel level) {
        return level != null ? level.name() : null;
    }
}

