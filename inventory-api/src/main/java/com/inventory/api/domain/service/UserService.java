package com.inventory.api.domain.service;

import com.inventory.api.domain.exception.EmailAlreadyExistsException;
import com.inventory.api.domain.model.Role;
import com.inventory.api.domain.model.User;
import com.inventory.api.domain.port.PasswordHasherPort;
import com.inventory.api.domain.repository.UserRepositoryPort;

public class UserService {
    private final UserRepositoryPort userRepositoryPort;
    private final PasswordHasherPort passwordHasherPort;

    public UserService(UserRepositoryPort userRepositoryPort, PasswordHasherPort passwordHasherPort) {
        this.userRepositoryPort = userRepositoryPort;
        this.passwordHasherPort = passwordHasherPort;
    }

    public User register(String email, String rawPassword){

        String normalizedEmail = email.trim().toLowerCase();
        if(userRepositoryPort.existsByEmail(normalizedEmail)){
            throw new EmailAlreadyExistsException(normalizedEmail);
        }
        User user = new User(null, normalizedEmail, passwordHasherPort.hash(rawPassword), Role.USER);
        return userRepositoryPort.save(user);
    }



}
