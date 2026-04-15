package com.example.rik.domain.forfaits.services;

import com.example.rik.domain.forfaits.models.Forfait;
import com.example.rik.domain.forfaits.ports.in.CreateForfaitUseCase;
import com.example.rik.domain.forfaits.ports.in.GetActiveForfaitsUseCase;
import com.example.rik.domain.forfaits.ports.in.comand.CreateForfaitDemand;
import com.example.rik.domain.forfaits.ports.in.response.CreateForfaitResponse;
import com.example.rik.domain.forfaits.ports.in.response.ForfaitDetails;
import com.example.rik.domain.forfaits.ports.out.ForfaitRepositoryPort;
import com.example.rik.domain.forfaits.ports.out.SiteExistPort;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;

import java.util.List;
import java.util.UUID;


@RequiredArgsConstructor
public class ForfaitService implements
        CreateForfaitUseCase,
        GetActiveForfaitsUseCase {

    private final ForfaitRepositoryPort forfaitRepository;
    private final SiteExistPort siteExist;

    @Override
    public CreateForfaitResponse create(CreateForfaitDemand comand){
        comand.getSiteIds().forEach(
                (siteId)->{
        if(!siteExist.existById(siteId)){
            throw new EntityNotFoundException("Ce site n'existe pas.");
        }
                }
        );

        Forfait newForfait = Forfait.builder()
                .dataGb(comand.getDataGb())
                .durationHours(comand.getDurationHours())
                .maxDevices(comand.getMaxDevices())
                .name(comand.getName())
                .siteIds(comand.getSiteIds())
                .price(comand.getPrice())
                .build();
        Forfait savedForfait= forfaitRepository.save(newForfait);
        return CreateForfaitResponse.builder()
                .id(savedForfait.getId())
                .dataGb(savedForfait.getDataGb())
                .maxDevices(savedForfait.getMaxDevices())
                .durationHours(savedForfait.getDurationHours())
                .name(savedForfait.getName())
                .price(savedForfait.getPrice())
                .siteIds(savedForfait.getSiteIds())
                .build();
    }

    @Override
    public List<ForfaitDetails> getActiveForfait(UUID siteId){
    return List.of();
    }
}
