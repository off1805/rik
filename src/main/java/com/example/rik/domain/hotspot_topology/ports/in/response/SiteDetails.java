package com.example.rik.domain.hotspot_topology.ports.in.response;

import lombok.*;

import java.util.UUID;

@Getter
@NoArgsConstructor(access = AccessLevel.PRIVATE)
@AllArgsConstructor(access = AccessLevel.PRIVATE)
@Builder
public class SiteDetails {
    private String name;
    private UUID id;
    private String location;
}
