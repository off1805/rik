package com.example.rik.domain.auth.ports.in;

import com.example.rik.domain.auth.ports.in.comand.RefreshTokenComand;
import com.example.rik.domain.auth.ports.in.response.JwtResponse;

public interface RefreshTokenUseCase {
    JwtResponse refresh(RefreshTokenComand command);
}
