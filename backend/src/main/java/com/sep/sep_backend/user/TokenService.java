package com.sep.sep_backend.user;

import org.springframework.stereotype.Service;

import java.time.Duration;
import java.time.Instant;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class TokenService {

    // In-Memory-Storage für Tokens (für Demo/Prototyp ausreichend)
    private final Map<String, AuthToken> tokens = new ConcurrentHashMap<>();

    // Token-Gültigkeit: 30 Minuten
    private final Duration tokenLifetime = Duration.ofMinutes(30);

    public AuthToken createTokenForUser(User user) {
        String value = UUID.randomUUID().toString();
        Instant expiresAt = Instant.now().plus(tokenLifetime);

        AuthToken token = new AuthToken(
                value,
                user.getId(),
                Set.of("USER"),     // einfache Standard-Rolle
                expiresAt
        );

        tokens.put(value, token);
        return token;
    }

    public Optional<AuthToken> verify(String value) {
        if (value == null || value.isBlank()) {
            return Optional.empty();
        }
        AuthToken token = tokens.get(value);
        if (token == null) {
            return Optional.empty();
        }
        if (token.getExpiresAt().isBefore(Instant.now())) {
            tokens.remove(value);
            return Optional.empty();
        }
        return Optional.of(token);
    }

    public void invalidate(String value) {
        if (value != null && !value.isBlank()) {
            tokens.remove(value);
        }
    }
}
