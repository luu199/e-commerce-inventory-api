package com.inventory.api.domain.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.inventory.api.domain.exception.EmailAlreadyExistsException;
import com.inventory.api.domain.model.Role;
import com.inventory.api.domain.model.User;
import com.inventory.api.domain.port.PasswordHasherPort;
import com.inventory.api.domain.repository.UserRepositoryPort;

@ExtendWith(MockitoExtension.class)
class UserServiceTest {
    @Mock UserRepositoryPort repo;
    @Mock PasswordHasherPort hasher;
    @InjectMocks UserService service;

    @Test
    @DisplayName("Registers a user with USER role and a hashed password")
    void register_whenEmailIsNew_savesUserWithHashedPassword() {
        when(repo.existsByEmail("ana@mail.com")).thenReturn(false);
        when(hasher.hash("secret123")).thenReturn("HASHED");
        when(repo.save(any(User.class))).thenAnswer(inv -> inv.getArgument(0));

        User result = service.register("Ana@Mail.com ", "secret123");

        assertEquals("ana@mail.com", result.getEmail());
        assertEquals("HASHED", result.getPasswordHash());
        assertEquals(Role.USER, result.getRole());
    }

    @Test
    @DisplayName("Throws when the email is already registered")
    void register_whenEmailExists_throwsException() {
        when(repo.existsByEmail("ana@mail.com")).thenReturn(true);

        assertThrows(EmailAlreadyExistsException.class,
                () -> service.register("ana@mail.com", "secret123"));
        verify(repo, never()).save(any());
    }
}