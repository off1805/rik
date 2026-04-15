package com.example.rik.domain.hotspot_topology.ports.out;

import com.example.rik.domain.hotspot_topology.models.Domain;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface DomainRepositoryPort {

    Domain save(Domain domain);
    Optional<Domain> getById(UUID id);
    List<Domain> getDomains(UUID userId);
}

