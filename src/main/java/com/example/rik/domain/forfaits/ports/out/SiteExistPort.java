package com.example.rik.domain.forfaits.ports.out;

import java.util.UUID;

public interface SiteExistPort {
    boolean existById(UUID siteId);
}
