package com.inventory.api.domain.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.when;

import java.util.Optional;



import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;

import com.inventory.api.domain.exception.InvalidCredentialsException;
import com.inventory.api.domain.model.Role;
import com.inventory.api.domain.model.User;
import com.inventory.api.domain.port.PasswordHasherPort;
import com.inventory.api.domain.port.TokenGeneratorPort;
import com.inventory.api.domain.repository.UserRepositoryPort;

@ExtendWith(MockitoExtension.class)
class AuthServiceTest {

    @Mock UserRepositoryPort repo;
    @Mock PasswordHasherPort hasher;
    @Mock TokenGeneratorPort tokenGenerator;
    @InjectMocks AuthService service;

    private final User user = new User(1L, "ana@mail.com", "HASHED", Role.USER);

    @Test
    @DisplayName("Returns a token when credentials are valid")
    void login_whenCredentialsAreValid_returnsToken() {
        when(repo.findByEmail("ana@mail.com")).thenReturn(Optional.of(user));
        when(hasher.matches("secret123", "HASHED")).thenReturn(true);
        when(tokenGenerator.generate(user)).thenReturn("TOKEN");

        assertEquals("TOKEN", service.login(" Ana@Mail.com", "secret123"));
    }

    @Test
    @DisplayName("Throws when the password is wrong")
    void login_whenPasswordIsWrong_throwsException() {
        when(repo.findByEmail("ana@mail.com")).thenReturn(Optional.of(user));
        when(hasher.matches("wrong", "HASHED")).thenReturn(false);

        assertThrows(InvalidCredentialsException.class,
                () -> service.login("ana@mail.com", "wrong"));
        verify(tokenGenerator, never()).generate(any());
    }

    @Test
    @DisplayName("Throws when the email does not exist")
    void login_whenEmailNotFound_throwsException() {
        when(repo.findByEmail("nadie@mail.com")).thenReturn(Optional.empty());

        assertThrows(InvalidCredentialsException.class,
                () -> service.login("nadie@mail.com", "secret123"));
    }
}