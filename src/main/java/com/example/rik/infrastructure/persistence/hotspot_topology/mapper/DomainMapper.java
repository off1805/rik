package com.example.rik.infrastructure.persistence.hotspot_topology.mapper;


import com.example.rik.domain.hotspot_topology.models.Domain;
import com.example.rik.infrastructure.persistence.hotspot_topology.entity.JpaDomainEntity;
import com.example.rik.infrastructure.persistence.identity.entity.JpaUserEntity;
import org.mapstruct.Context;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface DomainMapper {
    @Mapping(target = "adminId",source = "admin.id")
    Domain toDomain(JpaDomainEntity entity);

    @Mapping(target = "admin",expression = "java(jpaAdmin)" )
    JpaDomainEntity toEntity(Domain domain, @Context JpaUserEntity jpaAdmin);
}
