package com.example.rik.infrastructure.persistence.forfaits;

import com.example.rik.infrastructure.persistence.forfaits.entity.JpaForfaitEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface SpringDataForfaitRepository extends JpaRepository<JpaForfaitEntity, UUID> {

}
