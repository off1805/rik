package com.example.rik.domain.auth.ports.in;

import com.example.rik.domain.auth.ports.in.comand.LoginComand;
import com.example.rik.domain.auth.ports.in.response.JwtResponse;

public interface LoginUseCase {
    JwtResponse login(LoginComand command);
}
