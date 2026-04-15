package com.example.rik.domain.forfaits.ports.out;

import com.example.rik.domain.forfaits.models.Forfait;
import com.example.rik.domain.forfaits.ports.in.comand.CreateForfaitDemand;
import com.example.rik.domain.forfaits.ports.in.response.CreateForfaitResponse;

import java.util.List;
import java.util.UUID;

public interface ForfaitRepositoryPort {
    Forfait save(Forfait forfait);
    List<Forfait> getActive(UUID siteId);
    List<Forfait> getAll(UUID siteId);
}
