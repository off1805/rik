package com.example.rik.infrastructure.persistence.hotspot_topology.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.Getter;

import java.util.UUID;

@Data
@Entity
@Table(name = "sites")
public class JpaSiteEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private String address;

    @ManyToOne
    @JoinColumn(name = "domain_id",nullable = false)
    private JpaDomainEntity domain;
}
