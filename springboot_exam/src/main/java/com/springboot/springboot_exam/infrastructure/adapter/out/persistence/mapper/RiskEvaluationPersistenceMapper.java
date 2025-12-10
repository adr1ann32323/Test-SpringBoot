package com.springboot.springboot_exam.infrastructure.adapter.out.persistence.mapper;

import com.springboot.springboot_exam.domain.model.RiskEvaluation;
import com.springboot.springboot_exam.domain.model.RiskLevel;
import com.springboot.springboot_exam.infrastructure.adapter.out.persistence.entity.RiskEvaluationEntity;
import com.springboot.springboot_exam.infrastructure.adapter.out.persistence.entity.RiskLevelEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

/**
 * MapStruct mapper for converting between RiskEvaluation domain model and RiskEvaluationEntity
 */
@Mapper(componentModel = "spring")
public interface RiskEvaluationPersistenceMapper {

    @Mapping(target = "creditApplication", ignore = true)
    RiskEvaluationEntity toEntity(RiskEvaluation riskEvaluation);

    @Mapping(target = "creditApplication", ignore = true)
    RiskEvaluation toDomain(RiskEvaluationEntity entity);

    // Enum mappings
    default RiskLevelEntity toEntity(RiskLevel level) {
        if (level == null) return null;
        return RiskLevelEntity.valueOf(level.name());
    }

    default RiskLevel toDomain(RiskLevelEntity level) {
        if (level == null) return null;
        return RiskLevel.valueOf(level.name());
    }
}

