package com.example.rik.domain.identity.ports.in;

import java.util.UUID;

public interface DeleteUserUseCase {
    void delete(UUID userId);
}
