package com.example.rik.infrastructure.persistence.hotspot_topology;

import com.example.rik.domain.hotspot_topology.models.Domain;
import com.example.rik.domain.hotspot_topology.ports.out.DomainRepositoryPort;
import com.example.rik.infrastructure.persistence.hotspot_topology.entity.JpaDomainEntity;
import com.example.rik.infrastructure.persistence.hotspot_topology.mapper.DomainMapper;
import com.example.rik.infrastructure.persistence.identity.entity.JpaUserEntity;
import jakarta.persistence.EntityManager;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
@RequiredArgsConstructor
public class JpaDomainRepository implements DomainRepositoryPort {

    private final  SpringDataDomainRepository jpaRepo;
    private final DomainMapper domainMapper;
    private final EntityManager entityManager;

    @Override
    public Domain save(Domain domain){
        JpaUserEntity proxyAdmin= entityManager.getReference(JpaUserEntity.class,domain.getAdminId());
        JpaDomainEntity entity=jpaRepo.save(domainMapper.toEntity(domain,proxyAdmin));
        return domainMapper.toDomain(entity);

    }

    @Override
    public Optional<Domain> getById(UUID id){
        return jpaRepo.findById(id).map(domainMapper::toDomain);
    }
    @Override
    public List<Domain> getDomains(UUID userId){
        return jpaRepo.findAllByAdminId(userId).stream().map(domainMapper::toDomain).toList();
    }
}
