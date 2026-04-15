package com.example.rik.domain.hotspot_topology.models;

import lombok.*;

import java.time.Instant;
import java.util.UUID;

@Getter
@Builder
@NoArgsConstructor(access = AccessLevel.PRIVATE)
@AllArgsConstructor(access = AccessLevel.PRIVATE)
public class Routeur {
    private UUID id;
    private String name;
    private UUID siteId;
    private String vpnPublicKey;
    private String radiusSecretEncrypted;
    private String vpnIp;
    private EtatRouteur status;
    private Instant lastSeen;
    private String configFile;
    private Instant createdAt;
    private Instant deletedAt;

}
