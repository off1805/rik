package com.example.rik.domain.auth.model;

import lombok.*;

import java.time.Instant;
import java.util.UUID;

@Getter
@Setter
@Builder
@AllArgsConstructor(access = AccessLevel.PRIVATE)
@RequiredArgsConstructor(access = AccessLevel.PRIVATE)
public class RefreshToken {
    private UUID userId;
    private String token;
    private Instant expiresAt;
    private Boolean revoked;
    private Instant createdAt;

    public boolean isValid(){
        return expiresAt.isAfter(Instant.now()) && !revoked;
    }

}
