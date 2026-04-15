package com.example.rik.domain.hotspot_topology.ports.in;

import com.example.rik.domain.hotspot_topology.ports.in.response.DomainDetails;

import java.util.List;
import java.util.UUID;

public interface GetAllDomain {
    List<DomainDetails> getDomains(UUID userId);
}
