package com.example.rik.domain.auth.services;

import com.example.rik.domain.auth.exception.AccountDisabledException;
import com.example.rik.domain.auth.model.UserAuth;
import com.example.rik.domain.auth.ports.out.UserAuthPort;
import com.example.rik.domain.identity.exceptions.InvalidCredentialException;
import com.example.rik.domain.identity.exceptions.InvalidRefreshTokenException;
import com.example.rik.domain.auth.model.RefreshToken;
import com.example.rik.domain.identity.models.User;
import com.example.rik.domain.auth.ports.in.LoginUseCase;
import com.example.rik.domain.auth.ports.in.RefreshTokenUseCase;
import com.example.rik.domain.auth.ports.in.comand.LoginComand;
import com.example.rik.domain.auth.ports.in.comand.RefreshTokenComand;
import com.example.rik.domain.auth.ports.in.response.JwtResponse;
import com.example.rik.domain.auth.ports.out.RefreshTokenRepositoryPort;
import com.example.rik.domain.auth.ports.out.TokenGeneratorPort;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.Optional;
import java.util.UUID;

@Component
@RequiredArgsConstructor
public class AuthService implements  LoginUseCase, RefreshTokenUseCase{

    private final PasswordEncoder passwordEncoder;
    private final UserAuthPort userAuthPort;
    private final TokenGeneratorPort tokenGenerator;
    private final RefreshTokenRepositoryPort refreshTokenRepo;




    @Override
    public JwtResponse login(LoginComand comand){
        Optional<UserAuth> user= userAuthPort.getAuthUserByEmail(comand.getEmail());
        if(user.isEmpty()){
            throw new InvalidCredentialException("Email ou mot de passe invalide.");
        }
        if(!passwordEncoder.matches(comand.getRawPassword(),user.get().getPasswordHash())){
            throw new InvalidCredentialException("Email ou mot de passe invalide.");
        }
        if(!user.get().getActive()){
            throw new AccountDisabledException("Ce compte a ete bloque.");
        }

        User domainUser= User.builder()
                .id(user.get().getId())
                .role(user.get().getRole())
                .email(user.get().getEmail())
                .firstName(user.get().getFirstName())
                .build();
        String token= tokenGenerator.generateAccessToken(domainUser);

        RefreshToken refreshToken= tokenGenerator.generateRefreshToken(domainUser);
        refreshToken.setUserId(user.get().getId());
        refreshTokenRepo.save(refreshToken);
        return new JwtResponse(token,refreshToken.getToken());
    }


    @Override
    public JwtResponse refresh(RefreshTokenComand comand){
        Optional<UUID> userId= tokenGenerator.validateRefreshToken(comand.getRefreshToken());
        if(userId.isEmpty()){
            throw new InvalidRefreshTokenException("Jeton de rafraichissement invalide.");
        }
        Optional<UserAuth> user= userAuthPort.getAuthUserById(userId.get());
        if(user.isEmpty()){
            throw new EntityNotFoundException("Cet utilisateur n'existe pas.");
        }
        Optional<RefreshToken> currentRefreshToken= refreshTokenRepo.findByTokenHash(comand.getRefreshToken());
        if(currentRefreshToken.isEmpty()){
            throw new EntityNotFoundException("Ce refresh token n'existe pas.");
        }
        if(!currentRefreshToken.get().isValid()){
            throw new InvalidRefreshTokenException("Jeton de rafraichissement invalide.");
        }
        currentRefreshToken.get().setRevoked(true);
        refreshTokenRepo.save(currentRefreshToken.get());

        User domainUser= User.builder()
                .id(user.get().getId())
                .role(user.get().getRole())
                .email(user.get().getEmail())
                .firstName(user.get().getFirstName())
                .build();

        String token= tokenGenerator.generateAccessToken(domainUser);
        RefreshToken refreshToken= tokenGenerator.generateRefreshToken(domainUser);
        refreshToken.setUserId(user.get().getId());
        refreshTokenRepo.save(refreshToken);
        return new JwtResponse(token,refreshToken.getToken());
    }


}
