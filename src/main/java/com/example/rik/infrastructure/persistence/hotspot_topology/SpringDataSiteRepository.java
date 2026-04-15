package com.example.rik.infrastructure.persistence.hotspot_topology;

import com.example.rik.infrastructure.persistence.hotspot_topology.entity.JpaSiteEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface SpringDataSiteRepository extends JpaRepository<JpaSiteEntity, UUID> {
    List<JpaSiteEntity> findAllByDomainId(UUID domainId);
}
