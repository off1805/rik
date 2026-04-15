package com.example.rik.domain.hotspot_topology.ports.in.comand;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.UUID;

@Getter
@AllArgsConstructor
public class CreateSiteComand {
    private String name;
    private String address;
    private UUID domainId;
}
