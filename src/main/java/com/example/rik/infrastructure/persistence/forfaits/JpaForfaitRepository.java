package com.example.rik.infrastructure.persistence.forfaits;

import com.example.rik.domain.forfaits.models.Forfait;
import com.example.rik.domain.forfaits.ports.out.ForfaitRepositoryPort;
import com.example.rik.infrastructure.persistence.forfaits.entity.JpaForfaitEntity;
import com.example.rik.infrastructure.persistence.forfaits.mapper.ForfaitMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;


@Repository
@RequiredArgsConstructor
public class JpaForfaitRepository implements ForfaitRepositoryPort {

    private final SpringDataForfaitRepository jpaRepo;
    private final ForfaitMapper forfaitMapper;

    @Override
    public Forfait save(Forfait forfait){
        JpaForfaitEntity entity=jpaRepo.save(forfaitMapper.toEntity(forfait));
        return forfaitMapper.toDomain(entity);
    }

    @Override
    public List<Forfait> getActive(UUID siteId){
        return List.of();
    }


    @Override
   public  List<Forfait> getAll(UUID siteId){
        return List.of();
    }

}
