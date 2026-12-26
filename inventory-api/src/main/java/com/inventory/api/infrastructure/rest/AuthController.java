package com.inventory.api.infrastructure.rest;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.inventory.api.domain.model.User;
import com.inventory.api.domain.service.AuthService;
import com.inventory.api.domain.service.UserService;
import com.inventory.api.infrastructure.rest.dto.LoginRequest;
import com.inventory.api.infrastructure.rest.dto.RegisterRequest;
import com.inventory.api.infrastructure.rest.dto.TokenResponse;
import com.inventory.api.infrastructure.rest.dto.UserResponse;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
@RequestMapping("/api/auth")
public class AuthController {
    private final UserService userService;
    private final AuthService authService;

    

    public AuthController(UserService userService, AuthService authService) {
        this.userService = userService;
        this.authService = authService;
    }

    @PostMapping("/register")
    public ResponseEntity<UserResponse> register(@Valid @RequestBody RegisterRequest request) {
        User user = userService.register(request.email(), request.password());
        UserResponse body = new UserResponse(user.getId(), user.getEmail(), user.getRole());
        return ResponseEntity.status(HttpStatus.CREATED).body(body);
    }

    @PostMapping("/login")
    public ResponseEntity<TokenResponse> login(@Valid @RequestBody LoginRequest request){
        String token = authService.login(request.email(), request.password());
        return ResponseEntity.ok(new TokenResponse(token, "Bearer"));
    }
    
}
