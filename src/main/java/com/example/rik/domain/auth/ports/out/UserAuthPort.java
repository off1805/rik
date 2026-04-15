package com.example.rik.domain.auth.ports.out;

import com.example.rik.domain.auth.model.UserAuth;

import java.util.Optional;
import java.util.UUID;

public interface UserAuthPort {
    Optional<UserAuth> getAuthUserById(UUID userId);
    Optional<UserAuth> getAuthUserByEmail(String email);
}
