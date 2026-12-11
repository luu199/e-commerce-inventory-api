package com.inventory.api.domain.repository;

import java.util.Optional;

import com.inventory.api.domain.model.User;

public interface UserRepositoryPort {
    
    User save(User user);
    Optional<User> findByEmail(String email);
    boolean existsByEmail(String email);
}
