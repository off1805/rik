package com.example.rik.domain.forfaits.ports.in.response;

import lombok.*;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

@Getter
@Builder
@NoArgsConstructor(access = AccessLevel.PRIVATE)
@AllArgsConstructor(access = AccessLevel.PRIVATE)
public class CreateForfaitResponse {
    private UUID id;
    private String name;
    private  float durationHours;
    private float dataGb;
    private int maxDevices;
    private float price;
    private Boolean active;
    private List<UUID> siteIds;
}
