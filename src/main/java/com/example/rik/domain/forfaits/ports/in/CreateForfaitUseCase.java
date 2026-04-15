package com.example.rik.domain.forfaits.ports.in;

import com.example.rik.domain.forfaits.ports.in.comand.CreateForfaitDemand;
import com.example.rik.domain.forfaits.ports.in.response.CreateForfaitResponse;

public interface CreateForfaitUseCase {
    CreateForfaitResponse create(CreateForfaitDemand comand);
}
