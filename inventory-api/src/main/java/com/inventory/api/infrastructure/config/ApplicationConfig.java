package com.inventory.api.infrastructure.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.inventory.api.domain.port.PasswordHasherPort;
import com.inventory.api.domain.port.TokenGeneratorPort;
import com.inventory.api.domain.repository.ProductRepositoryPort;
import com.inventory.api.domain.repository.UserRepositoryPort;
import com.inventory.api.domain.service.AuthService;
import com.inventory.api.domain.service.ProductService;
import com.inventory.api.domain.service.UserService;

@Configuration 
public class ApplicationConfig {

    @Bean
    public ProductService productService(ProductRepositoryPort productRepositoryPort) {
        return new ProductService(productRepositoryPort);
    }

    @Bean
    public UserService userService(UserRepositoryPort repo, PasswordHasherPort hasher) {
        return new UserService(repo,hasher);
    }

    @Bean
    public AuthService authService(UserRepositoryPort repo,
                               PasswordHasherPort hasher,
                               TokenGeneratorPort tokenGenerator) {
        return new AuthService(repo, hasher, tokenGenerator);
    }
}
