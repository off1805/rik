package com.example.rik.infrastructure.persistence.hotspot_topology;

import com.example.rik.domain.hotspot_topology.models.Site;
import com.example.rik.domain.hotspot_topology.ports.out.SiteRepositoryPort;
import com.example.rik.infrastructure.persistence.hotspot_topology.entity.JpaDomainEntity;
import com.example.rik.infrastructure.persistence.hotspot_topology.entity.JpaSiteEntity;
import com.example.rik.infrastructure.persistence.hotspot_topology.mapper.SiteMapper;
import jakarta.persistence.EntityManager;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
@RequiredArgsConstructor
public class JpaSiteRepository implements SiteRepositoryPort {

    private final SpringDataSiteRepository jpaRepo;
    private final SiteMapper siteMapper;
    private final EntityManager entityManager;

    @Override
    public Site save(Site site){
        JpaDomainEntity proxyDomain= entityManager.getReference(JpaDomainEntity.class,site.getDomainId());
        JpaSiteEntity entity= jpaRepo.save(siteMapper.toEntity(site,proxyDomain));
        return siteMapper.toDomain(entity);
    }

    @Override
    public Optional<Site> getById(UUID id){
        return jpaRepo.findById(id).map(siteMapper::toDomain);
    }

    @Override
    public List<Site> getSites(UUID domainId){
        return jpaRepo.findAllByDomainId(domainId).stream().map(siteMapper::toDomain).toList();
    }
}
