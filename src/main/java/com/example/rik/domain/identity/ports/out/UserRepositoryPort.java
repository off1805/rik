package com.example.rik.domain.identity.ports.out;

import com.example.rik.domain.identity.models.User;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface UserRepositoryPort {
    User save(User user);
    Optional<User> getById(UUID id);
    Optional<User> getByEmail(String email);
    List<User> getUsers();

}
