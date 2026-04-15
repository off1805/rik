package com.example.rik.domain.forfaits.ports.in.comand;

import lombok.*;

import java.util.List;
import java.util.UUID;


@Getter
@Builder
@AllArgsConstructor(access = AccessLevel.PRIVATE)
@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class CreateForfaitDemand {
    private String name;
    private  float durationHours;
    private float dataGb;
    private int maxDevices;
    private float price;
    private List<UUID> siteIds;
}
