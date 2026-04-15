package com.example.rik.application.dto.auth;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;

@Getter
public class LoginRequestDto {
    @Email
    @NotNull
    private String email;
    @NotNull
    private String rawPassword;
}
