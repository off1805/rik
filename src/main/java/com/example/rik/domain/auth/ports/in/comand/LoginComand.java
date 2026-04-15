package com.example.rik.domain.auth.ports.in.comand;


import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public class LoginComand {
    private String email;
    private String rawPassword;
}
