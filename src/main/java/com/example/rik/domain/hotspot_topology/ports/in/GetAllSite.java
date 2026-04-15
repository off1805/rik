package com.example.rik.domain.hotspot_topology.ports.in;

import com.example.rik.domain.hotspot_topology.models.Site;
import com.example.rik.domain.hotspot_topology.ports.in.response.SiteDetails;

import java.util.List;
import java.util.UUID;

public interface GetAllSite {

    List<SiteDetails> getSite(UUID domainId);
}
