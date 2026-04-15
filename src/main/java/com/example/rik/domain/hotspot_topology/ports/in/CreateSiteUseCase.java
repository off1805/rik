package com.example.rik.domain.hotspot_topology.ports.in;

import com.example.rik.domain.hotspot_topology.ports.in.comand.CreateSiteComand;
import com.example.rik.domain.hotspot_topology.ports.in.response.CreateSiteResponse;

public interface CreateSiteUseCase {

    CreateSiteResponse createSite(CreateSiteComand comand);
}
