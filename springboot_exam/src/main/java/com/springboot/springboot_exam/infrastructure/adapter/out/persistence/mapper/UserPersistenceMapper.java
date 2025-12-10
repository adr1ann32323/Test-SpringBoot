package com.springboot.springboot_exam.infrastructure.adapter.out.persistence.mapper;

import com.springboot.springboot_exam.domain.model.Role;
import com.springboot.springboot_exam.domain.model.User;
import com.springboot.springboot_exam.infrastructure.adapter.out.persistence.entity.RoleEntity;
import com.springboot.springboot_exam.infrastructure.adapter.out.persistence.entity.UserEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.Set;
import java.util.stream.Collectors;

/**
 * MapStruct mapper for converting between User domain model and UserEntity
 */
@Mapper(componentModel = "spring", uses = {AffiliatePersistenceMapper.class})
public interface UserPersistenceMapper {

    UserEntity toEntity(User user);

    User toDomain(UserEntity entity);

    // Role set mappings
    default Set<RoleEntity> toEntityRoles(Set<Role> roles) {
        if (roles == null) return null;
        return roles.stream()
                .map(role -> RoleEntity.valueOf(role.name()))
                .collect(Collectors.toSet());
    }

    default Set<Role> toDomainRoles(Set<RoleEntity> roles) {
        if (roles == null) return null;
        return roles.stream()
                .map(role -> Role.valueOf(role.name()))
                .collect(Collectors.toSet());
    }
}

