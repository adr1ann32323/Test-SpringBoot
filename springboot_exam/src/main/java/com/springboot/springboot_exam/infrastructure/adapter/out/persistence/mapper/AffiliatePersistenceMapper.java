package com.springboot.springboot_exam.infrastructure.adapter.out.persistence.mapper;

import com.springboot.springboot_exam.domain.model.Affiliate;
import com.springboot.springboot_exam.domain.model.AffiliateStatus;
import com.springboot.springboot_exam.infrastructure.adapter.out.persistence.entity.AffiliateEntity;
import com.springboot.springboot_exam.infrastructure.adapter.out.persistence.entity.AffiliateStatusEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

/**
 * MapStruct mapper for converting between Affiliate domain model and AffiliateEntity
 */
@Mapper(componentModel = "spring")
public interface AffiliatePersistenceMapper {

    @Mapping(target = "applications", ignore = true)
    @Mapping(target = "user", ignore = true)
    AffiliateEntity toEntity(Affiliate affiliate);

    Affiliate toDomain(AffiliateEntity entity);

    // Enum mappings
    default AffiliateStatusEntity toEntity(AffiliateStatus status) {
        if (status == null) return null;
        return AffiliateStatusEntity.valueOf(status.name());
    }

    default AffiliateStatus toDomain(AffiliateStatusEntity status) {
        if (status == null) return null;
        return AffiliateStatus.valueOf(status.name());
    }
}

