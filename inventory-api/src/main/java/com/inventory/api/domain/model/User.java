package com.inventory.api.domain.model;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter 
@AllArgsConstructor
public class User {
    private final Long id;
    private final String email;
    private final String passwordHash;
    private final Role role;
}
