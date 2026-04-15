package com.example.rik.domain.hotspot_topology.models;

import lombok.*;

import java.util.UUID;

@Getter
@Builder
@NoArgsConstructor(access = AccessLevel.PRIVATE)
@AllArgsConstructor(access = AccessLevel.PRIVATE)
public class Domain {
    private UUID id;
    private String name;
    private UUID adminId;
}
