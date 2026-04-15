package com.example.rik.infrastructure.persistence.identity.mapper;


import com.example.rik.domain.identity.models.User;
import com.example.rik.infrastructure.persistence.identity.entity.JpaUserEntity;
import org.mapstruct.Mapper;


@Mapper(componentModel = "spring")
public interface UserMapper {
    User toDomain(JpaUserEntity entity);
    JpaUserEntity toEntity(User model);
}
