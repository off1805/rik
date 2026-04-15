package com.example.rik.domain.identity.ports.out;

import com.example.rik.domain.auth.model.RefreshToken;

public interface PersistRefreshTokenPort {
    RefreshToken save(RefreshToken token);
}
