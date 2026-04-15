package com.example.rik.infrastructure.persistence.forfaits.mapper;

import com.example.rik.domain.forfaits.models.Forfait;
import com.example.rik.infrastructure.persistence.forfaits.entity.JpaForfaitEntity;
import org.mapstruct.Mapper;


@Mapper(componentModel = "spring")
public interface ForfaitMapper {
    Forfait toDomain(JpaForfaitEntity entity);
    JpaForfaitEntity toEntity(Forfait model);
}
