package com.inventory.api.infrastructure.adapter.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.inventory.api.infrastructure.adapter.entity.UserEntity;


public interface SpringDataUserRepository extends JpaRepository<UserEntity, Long>{
    Optional<UserEntity>findByEmail(String email);
    boolean existsByEmail(String email);
    
}
