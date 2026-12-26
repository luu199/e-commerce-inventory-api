package com.inventory.api.domain.port;

import com.inventory.api.domain.model.User;

public interface TokenGeneratorPort {
    String generate(User user);
}
