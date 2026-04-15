package com.example.rik.domain.hotspot_topology.ports.out;

import java.util.UUID;

public interface UserExistsPort {
    boolean existById(UUID userId);
}
