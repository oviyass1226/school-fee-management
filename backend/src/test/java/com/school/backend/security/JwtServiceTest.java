package com.school.backend.security;

import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.JwtException;
import org.junit.jupiter.api.Test;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import static org.junit.jupiter.api.Assertions.*;

class JwtServiceTest {

    private static final String TEST_SECRET = "unit-test-secret-key-at-least-32-bytes-long";

    @Test
    void generatesAndValidatesJwtToken() {
        JwtService jwtService = new JwtService(TEST_SECRET, 60_000);
        String token = jwtService.generateToken("admin", "ADMIN");
        UserDetails user = User.withUsername("admin").password("x").roles("ADMIN").build();

        assertEquals("admin", jwtService.extractUsername(token));
        assertEquals("ADMIN", jwtService.extractRole(token));
        assertTrue(jwtService.isTokenValid(token, user));
    }

    @Test
    void rejectsExpiredJwtToken() {
        JwtService jwtService = new JwtService(TEST_SECRET, -1_000);
        String expiredToken = jwtService.generateToken("admin", "ADMIN");
        UserDetails user = User.withUsername("admin").password("x").roles("ADMIN").build();

        assertThrows(ExpiredJwtException.class, () -> jwtService.isTokenValid(expiredToken, user));
    }

    @Test
    void rejectsTamperedJwtToken() {
        JwtService jwtService = new JwtService(TEST_SECRET, 60_000);
        String token = jwtService.generateToken("admin", "ADMIN") + "tampered";
        UserDetails user = User.withUsername("admin").password("x").roles("ADMIN").build();

        assertThrows(JwtException.class, () -> jwtService.isTokenValid(token, user));
    }

    @Test
    void verifiesBcryptPasswordHashing() {
        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
        String hash = encoder.encode("test-pass-123");
        assertTrue(encoder.matches("test-pass-123", hash));
        assertFalse(encoder.matches("wrong-pass", hash));
    }
}
