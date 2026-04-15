package com.example.rik.infrastructure.persistence.identity.entity;


import com.example.rik.domain.identity.models.Role;
import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.annotations.CreationTimestamp;

import java.time.Instant;
import java.util.UUID;

@Data
@Entity
@Table(name = "users")
public class JpaUserEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(unique = true,nullable = false)
    private String email;

    @Column(name = "password_hash",nullable = false)
    private String passwordHash;

    @Column(name="phone_number",unique = true)
    private String phoneNumber;

    @Column(name="first_name")
    private String firstName;

    @Column(name="last_name")
    private String lastName;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private Role role;

    @Column(nullable = false)
    private Boolean active;

    @Column(nullable = false)
    private Boolean deleted;

    @CreationTimestamp
    @Column(name="created_at",updatable = false,nullable = false)
    private Instant createdAt;

    @PrePersist
    public void prePersist(){
        if(deleted==null){
            deleted=false;
        }
        if(active==null){
            active=true;
        }
    }
}
