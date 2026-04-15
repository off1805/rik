package com.example.rik.domain.hotspot_topology.ports.in.comand;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.UUID;

@Getter
@AllArgsConstructor
public class CreateDomainComand {
    private String name;
    private UUID adminId;
}
