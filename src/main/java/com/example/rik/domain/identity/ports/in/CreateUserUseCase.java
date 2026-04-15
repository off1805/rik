package com.example.rik.domain.identity.ports.in;

import com.example.rik.domain.identity.ports.in.comand.CreateUserComand;
import com.example.rik.domain.auth.ports.in.response.JwtResponse;

public interface CreateUserUseCase {
    JwtResponse create(CreateUserComand command);
}
