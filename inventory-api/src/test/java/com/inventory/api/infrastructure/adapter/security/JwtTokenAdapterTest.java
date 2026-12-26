package com.inventory.api.infrastructure.adapter.security;

import static org.junit.jupiter.api.Assertions.assertEquals;
import java.nio.charset.StandardCharsets;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import com.inventory.api.domain.model.Role;
import com.inventory.api.domain.model.User;


import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;




public class JwtTokenAdapterTest {
    
    private static final  String SECRET = "test-secret-test-secret-test-secret-123";

    @Test
    @DisplayName("Generates a signed token with subject and role")
    void generate_produceSignedTokenWithSubjectAndRole(){
        JwtTokenAdapter adapter = new JwtTokenAdapter(SECRET, 60);
        User user = new User(1L, "ana@mail.com", "HASHED", Role.ADMIN);

        String token = adapter.generate(user);

        Claims claims = Jwts.parser()
                .verifyWith(Keys.hmacShaKeyFor(SECRET.getBytes(StandardCharsets.UTF_8)))
                .build()
                .parseSignedClaims(token)
                .getPayload();

        assertEquals("ana@mail.com", claims.getSubject());
        assertEquals("ADMIN", claims.get("role", String.class));

    }
}
