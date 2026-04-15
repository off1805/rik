package com.example.rik.domain.identity.models;

import java.time.Instant;
import java.util.UUID;

import lombok.*;

@Getter
@Builder
@NoArgsConstructor(access = AccessLevel.PRIVATE)
@AllArgsConstructor(access = AccessLevel.PRIVATE)
public class User {
    private UUID id;
    private String email;
    private String passwordHash;
    private String phoneNumber;
    private String firstName;
    private String lastName;
    private Role role;
    private Boolean active;
    private Boolean deleted;
    private Instant createdAt;

    //Pour eveler les privileges d'un client a Administrateur wifi
    public void grantToAW(){
        this.role= Role.ADMIN_WIFI;
    }
    public void toggleStatus(){
        this.active=!this.active;}
    public void delete(){this.deleted=true;}
}
