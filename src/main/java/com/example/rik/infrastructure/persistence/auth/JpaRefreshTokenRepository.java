package com.example.rik.infrastructure.persistence.auth;

import com.example.rik.domain.auth.model.RefreshToken;
import com.example.rik.domain.auth.ports.out.RefreshTokenRepositoryPort;
import com.example.rik.domain.identity.ports.out.PersistRefreshTokenPort;
import com.example.rik.infrastructure.persistence.auth.entity.JpaRefreshTokenEntity;
import com.example.rik.infrastructure.persistence.identity.entity.JpaUserEntity;
import com.example.rik.infrastructure.persistence.auth.mapper.RefreshTokenMapper;
import jakarta.persistence.EntityManager;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class JpaRefreshTokenRepository implements RefreshTokenRepositoryPort, PersistRefreshTokenPort {
    private final SpringDataRefreshTokenRepository jpaRepo;
    private final RefreshTokenMapper tokenMapper;
    private final EntityManager entityManager;

    @Override
    public RefreshToken save(RefreshToken refreshToken){
        JpaUserEntity proxyEntity= entityManager.getReference(JpaUserEntity.class,refreshToken.getUserId());
        JpaRefreshTokenEntity entity= jpaRepo.save(tokenMapper.toEntity(refreshToken,proxyEntity));
        return tokenMapper.toDomain(entity);
    }

    @Override
    public Optional<RefreshToken> findByTokenHash(String tokenHash){
        return jpaRepo.findById(tokenHash).map(tokenMapper::toDomain);
    }

    @Override
    public void deleteByTokenHash(String tokenHash){
        jpaRepo.deleteById(tokenHash);
    }
}
