package com.example.rik.domain.auth.model;

import com.example.rik.domain.identity.models.Role;
import lombok.*;

import java.util.UUID;


@Getter
@Builder
@NoArgsConstructor(access = AccessLevel.PRIVATE)
@AllArgsConstructor(access = AccessLevel.PRIVATE)
public class UserAuth {
    private UUID id;
    private String email;
    private String passwordHash;
    private Role role;
    private Boolean active;
    private String firstName;


}
