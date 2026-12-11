package com.inventory.api.infrastructure.rest.dto;

import com.inventory.api.domain.model.Role;

public record UserResponse(Long id, String email, Role role) {
    
}
