package com.inventory.api.domain.service;

import com.inventory.api.domain.exception.InvalidCredentialsException;
import com.inventory.api.domain.model.User;
import com.inventory.api.domain.port.PasswordHasherPort;
import com.inventory.api.domain.port.TokenGeneratorPort;
import com.inventory.api.domain.repository.UserRepositoryPort;

public class AuthService {

    private final UserRepositoryPort userRepositoryPort;
    private final PasswordHasherPort passwordHasher;
    private final TokenGeneratorPort tokenGenerator;

    public AuthService(UserRepositoryPort userRepositoryPort, PasswordHasherPort passwordHasher,
            TokenGeneratorPort tokenGenerator) {
        this.userRepositoryPort = userRepositoryPort;
        this.passwordHasher = passwordHasher;
        this.tokenGenerator = tokenGenerator;
    }

    public String login(String email,String rawPassword){
        String normalizedEmail = email.trim().toLowerCase();
        User user = userRepositoryPort.findByEmail(normalizedEmail)
                .orElseThrow(InvalidCredentialsException::new);

        if (!passwordHasher.matches(rawPassword, user.getPasswordHash())) {
            throw new InvalidCredentialsException();
        }
        return tokenGenerator.generate(user);
    }

}
