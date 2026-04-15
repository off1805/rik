package com.example.rik.infrastructure.persistence.auth;

import com.example.rik.infrastructure.persistence.auth.entity.JpaRefreshTokenEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SpringDataRefreshTokenRepository extends JpaRepository<JpaRefreshTokenEntity,String> {
}
