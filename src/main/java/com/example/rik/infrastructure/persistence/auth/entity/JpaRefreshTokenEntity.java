package com.example.rik.infrastructure.persistence.auth.entity;

import com.example.rik.infrastructure.persistence.identity.entity.JpaUserEntity;
import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.annotations.CreationTimestamp;

import java.time.Instant;

@Data
@Entity
@Table(name = "refresh_token")
public class JpaRefreshTokenEntity {
    @Id
    private String token;

    @ManyToOne
    @JoinColumn(name="user_id",nullable = false)
    private JpaUserEntity user;

    @CreationTimestamp
    @Column(name= "created_at",nullable=false)
    private Instant createdAt;

    @Column(name = "expires_at",nullable=false)
    private Instant expiresAt;

    @Column(nullable = false)
    private Boolean revoked;

    @PrePersist
    public void prePersist(){
        if(revoked==null){
            revoked=false;
        }
    }

}
