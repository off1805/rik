package com.example.rik.infrastructure.persistence.identity;

import com.example.rik.domain.auth.model.UserAuth;
import com.example.rik.domain.auth.ports.out.UserAuthPort;
import com.example.rik.domain.hotspot_topology.ports.out.UserExistsPort;
import com.example.rik.domain.identity.models.User;
import com.example.rik.domain.identity.ports.out.UserRepositoryPort;
import com.example.rik.infrastructure.persistence.identity.entity.JpaUserEntity;
import com.example.rik.infrastructure.persistence.identity.mapper.UserMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
@RequiredArgsConstructor
public class JpaUserRepository implements UserRepositoryPort, UserAuthPort, UserExistsPort {

    private final SpringDataUserRepository jpaRepo;
    private final UserMapper userMapper;
@Override
    public boolean existById(UUID userId){
        return jpaRepo.existsById(userId);
    }

    @Override
    public User save(User user){
        JpaUserEntity entity= userMapper.toEntity(user);
        JpaUserEntity createdEntity= jpaRepo.save(entity);
        return userMapper.toDomain(createdEntity);
    }

    @Override
    public Optional<User> getById(UUID id){
        Optional<JpaUserEntity> entity= jpaRepo.findById(id);
        return entity.map(userMapper::toDomain);
    }

    @Override
    public Optional<User> getByEmail(String email){
        Optional<JpaUserEntity> entity= jpaRepo.findByEmail(email);
        return entity.map(userMapper::toDomain);
    }

    @Override
    public Optional<UserAuth> getAuthUserById(UUID userId){
        return jpaRepo.findById(userId)
                .map(entity -> UserAuth.builder()
                        .id(entity.getId())
                        .email(entity.getEmail())
                        .passwordHash(entity.getPasswordHash())
                        .role(entity.getRole())
                        .active(entity.getActive())
                        .build());
    }

    @Override
   public  Optional<UserAuth> getAuthUserByEmail(String email){
        return jpaRepo.findByEmail(email)
                .map(entity -> UserAuth.builder()
                        .id(entity.getId())
                        .email(entity.getEmail())
                        .passwordHash(entity.getPasswordHash())
                        .role(entity.getRole())
                        .active(entity.getActive())
                        .build());
   }

    @Override
    public List<User> getUsers(){
        return jpaRepo.findAll().stream().map(userMapper::toDomain).toList();
    }
}
