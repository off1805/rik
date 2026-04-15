package com.example.rik.domain.hotspot_topology.services;

import com.example.rik.domain.hotspot_topology.models.Domain;
import com.example.rik.domain.hotspot_topology.models.Site;
import com.example.rik.domain.hotspot_topology.ports.in.CreateDomainUseCase;
import com.example.rik.domain.hotspot_topology.ports.in.CreateSiteUseCase;
import com.example.rik.domain.hotspot_topology.ports.in.GetAllDomain;
import com.example.rik.domain.hotspot_topology.ports.in.GetAllSite;
import com.example.rik.domain.hotspot_topology.ports.in.comand.CreateDomainComand;
import com.example.rik.domain.hotspot_topology.ports.in.comand.CreateSiteComand;
import com.example.rik.domain.hotspot_topology.ports.in.response.CreateDomainResponse;
import com.example.rik.domain.hotspot_topology.ports.in.response.CreateSiteResponse;
import com.example.rik.domain.hotspot_topology.ports.in.response.DomainDetails;
import com.example.rik.domain.hotspot_topology.ports.in.response.SiteDetails;
import com.example.rik.domain.hotspot_topology.ports.out.DomainRepositoryPort;
import com.example.rik.domain.hotspot_topology.ports.out.SiteRepositoryPort;
import com.example.rik.domain.hotspot_topology.ports.out.UserExistsPort;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Component

@RequiredArgsConstructor
public class HotspotTopologyService implements
        CreateDomainUseCase,
        CreateSiteUseCase,
        GetAllDomain,
        GetAllSite {

    private final UserExistsPort userExists;
    private final  DomainRepositoryPort domainRepository;
    private final SiteRepositoryPort siteRepository;

    @Override
    public CreateDomainResponse createDomain(CreateDomainComand comand){
        Domain newDomain= Domain.builder()
                .adminId(comand.getAdminId())
                .name(comand.getName())
                .build();
       Domain savedDomain=domainRepository.save(newDomain);
        return new CreateDomainResponse(savedDomain.getName(),savedDomain.getId());
    }



    @Override
    public CreateSiteResponse createSite(CreateSiteComand comand){
        Optional<Domain> domain= domainRepository.getById(comand.getDomainId());
        if(domain.isEmpty()){
            throw new EntityNotFoundException("Ce domain n'existe pas.");
        }
        Site newSite= Site.builder()
                .domainId(domain.get().getId())
                .name(comand.getName())
                .address(comand.getAddress())
                .build();
        Site savedSite= siteRepository.save(newSite);
        return new CreateSiteResponse(savedSite.getName(),savedSite.getId(), savedSite.getAddress());
    }

    @Override
    public List<DomainDetails> getDomains(UUID userId){
      return   domainRepository.getDomains(userId).stream().map(
              e-> DomainDetails.builder()
                      .id(e.getId())
                      .name(e.getName())
                      .build()).toList();
    }

    @Override
    public List<SiteDetails> getSite(UUID domainId){
        return   siteRepository.getSites(domainId).stream().map(
                e-> SiteDetails.builder()
                        .id(e.getId())
                        .name(e.getName())
                        .location(e.getAddress())
                        .build()).toList();
    }

}
