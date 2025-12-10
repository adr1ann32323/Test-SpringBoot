package com.springboot.springboot_exam.infrastructure.adapter.out.persistence.mapper;

import com.springboot.springboot_exam.domain.model.CreditApplication;
import com.springboot.springboot_exam.domain.model.CreditApplicationStatus;
import com.springboot.springboot_exam.infrastructure.adapter.out.persistence.entity.CreditApplicationEntity;
import com.springboot.springboot_exam.infrastructure.adapter.out.persistence.entity.CreditApplicationStatusEntity;
import org.mapstruct.Mapper;

/**
 * MapStruct mapper for converting between CreditApplication domain model and CreditApplicationEntity
 */
@Mapper(componentModel = "spring", uses = {AffiliatePersistenceMapper.class, RiskEvaluationPersistenceMapper.class})
public interface CreditApplicationPersistenceMapper {

    CreditApplicationEntity toEntity(CreditApplication application);

    CreditApplication toDomain(CreditApplicationEntity entity);

    // Enum mappings
    default CreditApplicationStatusEntity toEntity(CreditApplicationStatus status) {
        if (status == null) return null;
        return CreditApplicationStatusEntity.valueOf(status.name());
    }

    default CreditApplicationStatus toDomain(CreditApplicationStatusEntity status) {
        if (status == null) return null;
        return CreditApplicationStatus.valueOf(status.name());
    }
}

