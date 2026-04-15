package com.example.rik.infrastructure.persistence.hotspot_topology;

import com.example.rik.infrastructure.persistence.hotspot_topology.entity.JpaDomainEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface SpringDataDomainRepository extends JpaRepository<JpaDomainEntity, UUID> {
    List<JpaDomainEntity> findAllByAdminId(UUID userId);
}
