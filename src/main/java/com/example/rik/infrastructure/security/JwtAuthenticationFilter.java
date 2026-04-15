package com.example.rik.infrastructure.security;

import com.example.rik.domain.identity.exceptions.InvalidTokenException;
import com.example.rik.domain.auth.ports.out.TokenGeneratorPort;
import io.jsonwebtoken.Claims;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Component
@RequiredArgsConstructor
public class JwtAuthenticationFilter extends OncePerRequestFilter {
    private final TokenGeneratorPort tokenService;

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse  response,
                                    FilterChain filterChain)
            throws ServletException, IOException{
        String header= request.getHeader("Authorization");
        if(header!=null && header.startsWith("Bearer ")){
            String token= header.substring(7);
            try{
                Optional<Claims> claims=tokenService.validateAccessToken(token);
                if(claims.isEmpty()){
                    throw new ServletException("Token non valide.");
                }
                UUID userId= UUID.fromString(claims.get().getSubject());
                String role= claims.get().get("role", String.class);
                List<GrantedAuthority> authorities= new ArrayList<>();
                authorities.add(new SimpleGrantedAuthority("ROLE_"+role));
                UsernamePasswordAuthenticationToken auth=
                        new UsernamePasswordAuthenticationToken(
                                userId,
                                null,
                                authorities
                        );
                SecurityContextHolder.getContext().setAuthentication(auth);
            }catch (InvalidTokenException e){
                SecurityContextHolder.clearContext();
            }
        }
        filterChain.doFilter(request,response);
    }
}
