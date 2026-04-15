package com.example.rik.application.dto.auth;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;

@Getter
public class SignInRequestDto {
    @Email
    @NotNull
    private String email;
    @NotNull
    private String rawPassword;
    @NotNull
    private String firstName;
    @NotNull
    private String lastName;
    @NotNull
    private String phoneNumber;
}
