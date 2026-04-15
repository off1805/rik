package com.example.rik.infrastructure.security;

import com.example.rik.domain.auth.model.RefreshToken;
import com.example.rik.domain.identity.models.User;
import com.example.rik.domain.auth.ports.out.TokenGeneratorPort;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.Date;
import java.util.Optional;
import java.util.UUID;

@Component
public class JwtTokenProvider implements TokenGeneratorPort , com.example.rik.domain.identity.ports.out.TokenGeneratorPort {

    @Value("${jwt.secret}")
    private String secret;

    @Override
    public String generateAccessToken(User user){
        return Jwts.builder()
                .subject(user.getId().toString())
                .claim("role",user.getRole())
                .claim("email",user.getEmail())
                .claim("firstName",user.getFirstName())
                .issuedAt( Date.from( Instant.now()))
                .expiration(Date.from(Instant.now().plus(15,ChronoUnit.MINUTES)))
                .signWith(Keys.hmacShaKeyFor(secret.getBytes()))
                .compact();
    }


    @Override
    public RefreshToken generateRefreshToken(User user){
        Date expiresDate= Date.from(Instant.now().plus(7, ChronoUnit.DAYS));
        String hashToken=Jwts.builder()
                .subject(user.getId().toString())
                .expiration(expiresDate)
                .signWith(Keys.hmacShaKeyFor(secret.getBytes()))
                .compact();
        return RefreshToken.builder()
                .token(hashToken)
                .expiresAt(expiresDate.toInstant())
                .build();
    }


    @Override
    public Optional<Claims> validateAccessToken(String token){
        try{
            Claims claims= Jwts.parser()
                    .verifyWith(Keys.hmacShaKeyFor(secret.getBytes()))
                    .build()
                    .parseSignedClaims(token)
                    .getPayload();
            return Optional.of(claims);
        }catch(JwtException e){
            return Optional.empty();
        }
    }


    @Override
    public Optional<UUID> validateRefreshToken(String token){
        try{
            Claims claims = Jwts.parser()
                    .verifyWith(Keys.hmacShaKeyFor(secret.getBytes()))
                    .build()
                    .parseSignedClaims(token)
                    .getPayload();
            UUID userId= UUID.fromString(claims.getSubject());
            return Optional.of(userId);

        }catch (JwtException | IllegalArgumentException e){
            return Optional.empty();
        }
    }


    public void revokeRefreshToken(String token){

    }
}
