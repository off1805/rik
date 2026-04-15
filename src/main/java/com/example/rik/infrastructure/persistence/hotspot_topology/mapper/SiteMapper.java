package com.example.rik.infrastructure.persistence.hotspot_topology.mapper;


import com.example.rik.domain.hotspot_topology.models.Domain;
import com.example.rik.domain.hotspot_topology.models.Site;
import com.example.rik.infrastructure.persistence.hotspot_topology.entity.JpaDomainEntity;
import com.example.rik.infrastructure.persistence.hotspot_topology.entity.JpaSiteEntity;
import com.example.rik.infrastructure.persistence.identity.entity.JpaUserEntity;
import org.mapstruct.Context;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface SiteMapper {
    @Mapping(target = "domainId",source = "domain.id")
    Site toDomain(JpaSiteEntity entity);

    @Mapping(target = "domain",expression = "java(jpaDomain)" )
    JpaSiteEntity toEntity(Site model, @Context JpaDomainEntity jpaDomain);
}
