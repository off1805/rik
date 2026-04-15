package com.example.rik.domain.identity.ports.out;

import com.example.rik.domain.auth.model.RefreshToken;
import com.example.rik.domain.auth.model.UserAuth;
import com.example.rik.domain.identity.models.User;
import io.jsonwebtoken.Claims;

import java.util.Optional;
import java.util.UUID;

public interface TokenGeneratorPort {
    String generateAccessToken(User user);
    RefreshToken generateRefreshToken(User user);
    Optional<Claims> validateAccessToken(String token);
    Optional<UUID> validateRefreshToken(String token);
    void revokeRefreshToken(String token);
}