package com.example.rik.infrastructure.persistence.hotspot_topology.entity;

import com.example.rik.infrastructure.persistence.identity.entity.JpaUserEntity;
import jakarta.persistence.*;
import lombok.Data;

import java.util.UUID;

@Data
@Entity
@Table(name = "domain")
public class JpaDomainEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(nullable = false)
    private String name;

    @ManyToOne
    @JoinColumn(name = "admin_id",nullable = false)
    private JpaUserEntity admin;

}
