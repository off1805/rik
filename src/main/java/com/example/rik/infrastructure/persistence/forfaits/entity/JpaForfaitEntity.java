package com.example.rik.infrastructure.persistence.forfaits.entity;

import com.example.rik.infrastructure.persistence.hotspot_topology.entity.JpaSiteEntity;
import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "forfaits")
public class JpaForfaitEntity {
    @Id
    @GeneratedValue( strategy = GenerationType.UUID)
    private UUID id;

    @Column(nullable = false)
    private String name;

    @Column(name = "duration_hours",nullable = false)
    private  float durationHours;

    @Column(name="data_gb")
    private float dataGb;

    @Column(name="max_devices")
    private int maxDevices;

    private float price;

    @CreationTimestamp
    private Instant createdAt;

    private Boolean active;

    @Column(name = "deleted_at")
    private Instant deletedAt;

    @OneToMany
    private List<JpaSiteEntity> site;
}
