package com.example.rik.domain.forfaits.models;

import lombok.*;

import java.time.Duration;
import java.time.Instant;
import java.util.List;
import java.util.UUID;

@Getter
@Builder
@AllArgsConstructor(access = AccessLevel.PRIVATE)
@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class Forfait {

    private UUID id;
    private String name;
    private  float durationHours;
    private float dataGb;
    private int maxDevices;
    private float price;
    private Instant createdAt;
    private Boolean active;
    private Instant deletedAt;
    private List<UUID> siteIds;

}
