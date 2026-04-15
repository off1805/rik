package com.example.rik.domain.hotspot_topology.ports.in;

import com.example.rik.domain.hotspot_topology.ports.in.comand.CreateDomainComand;
import com.example.rik.domain.hotspot_topology.ports.in.response.CreateDomainResponse;

public interface CreateDomainUseCase {

    CreateDomainResponse createDomain(CreateDomainComand comand);
}
