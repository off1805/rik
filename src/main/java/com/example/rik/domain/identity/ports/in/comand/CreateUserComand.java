package com.example.rik.domain.identity.ports.in.comand;
import lombok.*;
@Getter
@AllArgsConstructor
public class CreateUserComand {
    private String email;
    private String rawPassword;
    private String firstName;
    private String lastName;
    private String phoneNumber;
}
