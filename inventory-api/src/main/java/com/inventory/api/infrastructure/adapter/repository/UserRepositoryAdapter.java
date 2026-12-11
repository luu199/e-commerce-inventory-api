package com.inventory.api.infrastructure.adapter.repository;

import java.util.Optional;

import org.springframework.stereotype.Component;

import com.inventory.api.domain.model.User;
import com.inventory.api.domain.repository.UserRepositoryPort;
import com.inventory.api.infrastructure.adapter.entity.UserEntity;

@Component
public class UserRepositoryAdapter implements UserRepositoryPort{
    
    private final SpringDataUserRepository jpaRepository;

    public UserRepositoryAdapter(SpringDataUserRepository jpaRepository) {
        this.jpaRepository = jpaRepository;
    }

    @Override
    public User save(User user){
        UserEntity saved= jpaRepository.save(toEntity(user));
        return toDomain(saved);
    }

    @Override
    public Optional<User> findByEmail(String email){
        return jpaRepository.findByEmail(email).map(this::toDomain);
    }

    @Override
    public boolean existsByEmail(String email){
        return jpaRepository.existsByEmail(email);
    }

    private UserEntity toEntity(User u) {
        return new UserEntity(u.getId(), u.getEmail(), u.getPasswordHash(), u.getRole());
    }

    private User toDomain(UserEntity e) {
        return new User(e.getId(), e.getEmail(), e.getPasswordHash(), e.getRole());
    }

}
