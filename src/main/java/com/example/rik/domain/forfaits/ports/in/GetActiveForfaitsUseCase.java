package com.example.rik.domain.forfaits.ports.in;

import com.example.rik.domain.forfaits.ports.in.response.ForfaitDetails;

import java.util.List;
import java.util.UUID;

public interface GetActiveForfaitsUseCase {
    List<ForfaitDetails> getActiveForfait(UUID siteId);
}
