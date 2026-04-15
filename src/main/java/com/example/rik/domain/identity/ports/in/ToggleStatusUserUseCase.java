package com.example.rik.domain.identity.ports.in;

import com.example.rik.domain.identity.ports.in.response.UserDetails;

import java.util.UUID;

public interface ToggleStatusUserUseCase {
    UserDetails toggleStatus(UUID userId);
}
