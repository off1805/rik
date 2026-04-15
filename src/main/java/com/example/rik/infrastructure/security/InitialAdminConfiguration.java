package com.example.rik.infrastructure.security;

import com.example.rik.domain.identity.models.Role;
import com.example.rik.domain.identity.models.User;
import com.example.rik.domain.identity.ports.in.comand.CreateUserComand;
import com.example.rik.domain.identity.services.IdentityService;
import com.example.rik.infrastructure.persistence.identity.JpaUserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.transaction.annotation.Transactional;

@Configuration
@RequiredArgsConstructor
public class InitialAdminConfiguration {
    private final IdentityService identityService;
    private final JpaUserRepository repo;
    private final PasswordEncoder passwordEncoder;

    @Bean
    @Transactional
    CommandLineRunner initDataBase(){
        return args -> {
            if(repo.getByEmail("admin@gmail.com").isEmpty()) {
                repo.save(User.builder()
                        .email("admin@gmail.com")
                        .role(Role.ADMIN)
                        .passwordHash(passwordEncoder.encode("admin"))
                        .lastName("admin")
                        .firstName("admin")
                        .phoneNumber("6 66 66 66 66")
                        .build()
                );
            }

        };
    }

}
