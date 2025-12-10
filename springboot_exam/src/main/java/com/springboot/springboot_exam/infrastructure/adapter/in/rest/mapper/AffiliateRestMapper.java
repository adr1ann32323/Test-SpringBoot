package com.springboot.springboot_exam.infrastructure.adapter.in.rest.mapper;

import com.springboot.springboot_exam.domain.model.Affiliate;
import com.springboot.springboot_exam.domain.model.AffiliateStatus;
import com.springboot.springboot_exam.infrastructure.adapter.in.rest.dto.affiliate.AffiliateRequest;
import com.springboot.springboot_exam.infrastructure.adapter.in.rest.dto.affiliate.AffiliateResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

/**
 * MapStruct mapper for Affiliate DTOs
 */
@Mapper(componentModel = "spring")
public interface AffiliateRestMapper {

    @Mapping(target = "id", ignore = true)
    Affiliate toDomain(AffiliateRequest request);

    AffiliateResponse toResponse(Affiliate affiliate);

    // Custom mappings for status
    default AffiliateStatus mapStatus(String status) {
        return AffiliateStatus.valueOf(status.toUpperCase());
    }

    default String mapStatus(AffiliateStatus status) {
        return status != null ? status.name() : null;
    }
}

