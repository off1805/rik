package com.example.rik.domain.identity.services;

import com.example.rik.domain.auth.exception.EmailAlreadyExistException;
import com.example.rik.domain.auth.model.RefreshToken;
import com.example.rik.domain.auth.ports.in.response.JwtResponse;
import com.example.rik.domain.identity.models.Role;
import com.example.rik.domain.identity.models.User;
import com.example.rik.domain.identity.ports.in.*;
import com.example.rik.domain.identity.ports.in.comand.CreateUserComand;
import com.example.rik.domain.identity.ports.in.comand.GetUsersCommand;
import com.example.rik.domain.identity.ports.in.comand.GrantToAWComand;
import com.example.rik.domain.identity.ports.in.response.UserDetails;
import com.example.rik.domain.identity.ports.out.PersistRefreshTokenPort;
import com.example.rik.domain.identity.ports.out.TokenGeneratorPort;
import com.example.rik.domain.identity.ports.out.UserRepositoryPort;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@RequiredArgsConstructor
@Component
public class IdentityService implements
        CreateUserUseCase,
        GrantToAdminWifiUseCase,
        GetUsersUseCase,
        ToggleStatusUserUseCase,
        DeleteUserUseCase {

    private final PasswordEncoder passwordEncoder;
    private final UserRepositoryPort userRepository;
    private final TokenGeneratorPort tokenGenerator;
    private final PersistRefreshTokenPort persistToken;

    @Override
    public void grantToAW(GrantToAWComand comand){
        Optional<User> user= userRepository.getById(comand.getUserId());
        if(user.isEmpty()){
            throw new EntityNotFoundException("Cet utilisateur n'existe pas.");
        }
        user.get().grantToAW();
        userRepository.save(user.get());
    }

    @Override
    public JwtResponse create(CreateUserComand comand){
        if(userRepository.getByEmail(comand.getEmail()).isPresent()){
            throw new EmailAlreadyExistException("Un utisateur existe deja avec cet email");
        }
        User newUser= User.builder()
                .email(comand.getEmail())
                .firstName(comand.getFirstName())
                .lastName(comand.getLastName())
                .phoneNumber(comand.getPhoneNumber())
                .passwordHash(passwordEncoder.encode(comand.getRawPassword()))
                .role(Role.CLIENT)
                .build();
        User savedUser= userRepository.save(newUser);
        String token= tokenGenerator.generateAccessToken(savedUser);
        RefreshToken refreshToken= tokenGenerator.generateRefreshToken(savedUser);
        refreshToken.setUserId(savedUser.getId());
        persistToken.save(refreshToken);
        return new JwtResponse(token,refreshToken.getToken());
    }

    @Override
    public List<UserDetails> getUsers(GetUsersCommand comand){
      return  userRepository.getUsers().stream().map(model->UserDetails.builder()
                .id(model.getId())
                .active(model.getActive())
                .email(model.getEmail())
                .role(model.getRole())
              .createdAt(model.getCreatedAt())
                .build()).toList();
    }

    @Override
    public UserDetails toggleStatus(UUID userId){
        User user =userRepository.getById(userId).orElseThrow(
                ()->new EntityNotFoundException("Cet utilisateur n'existe pas."));
        user.toggleStatus();
        User newUser=userRepository.save(user);
       return  UserDetails.builder()
               .id(user.getId())
               .email(user.getEmail())
               .role(user.getRole())
               .createdAt(user.getCreatedAt())
               .active(user.getActive())
               .build();
    }

    @Override
    public void delete(UUID userId){
        User user =userRepository.getById(userId).orElseThrow(
                ()->new EntityNotFoundException("Cet utilisateur n'existe pas."));
        user.delete();
        userRepository.save(user);
    }
}
