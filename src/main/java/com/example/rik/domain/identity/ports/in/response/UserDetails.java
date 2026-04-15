package com.example.rik.domain.identity.ports.in.response;


import com.example.rik.domain.identity.models.Role;
import lombok.*;

import java.time.Instant;
import java.util.UUID;

@Getter
@Builder
@NoArgsConstructor(access = AccessLevel.PRIVATE)
@AllArgsConstructor(access = AccessLevel.PRIVATE)
public class UserDetails {
    private UUID id;
    private String email;
    private Role role;
    private Boolean active;
    private Instant createdAt;

}
