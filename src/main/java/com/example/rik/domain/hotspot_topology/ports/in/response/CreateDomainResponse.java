package com.example.rik.domain.hotspot_topology.ports.in.response;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Getter
@NoArgsConstructor
@AllArgsConstructor
public class CreateDomainResponse {
    private String name;
    private UUID id;

}
