package com.example.rik.domain.hotspot_topology.ports.out;

import com.example.rik.domain.hotspot_topology.models.Domain;
import com.example.rik.domain.hotspot_topology.models.Site;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface SiteRepositoryPort {
    Site save(Site site);
    Optional<Site> getById(UUID id);
    List<Site> getSites(UUID domainId);
}
