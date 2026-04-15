package com.example.rik.infrastructure.persistence.auth.mapper;

import com.example.rik.domain.auth.model.RefreshToken;
import com.example.rik.infrastructure.persistence.auth.entity.JpaRefreshTokenEntity;
import com.example.rik.infrastructure.persistence.identity.entity.JpaUserEntity;
import org.mapstruct.Context;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface RefreshTokenMapper {
    @Mapping(target = "userId", source = "user.id")
    RefreshToken toDomain(JpaRefreshTokenEntity entity);

    @Mapping(target = "user", expression = "java(proxyUser)")
    JpaRefreshTokenEntity toEntity(RefreshToken model, @Context JpaUserEntity proxyUser);
}
