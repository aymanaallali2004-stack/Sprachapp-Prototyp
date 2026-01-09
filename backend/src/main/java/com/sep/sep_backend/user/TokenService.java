package com.sep.sep_backend.user;

import org.springframework.stereotype.Service;

import java.time.Duration;
import java.time.Instant;
import java.util.Optional;
import java.util.UUID;

@Service
public class TokenService {

    private final AuthTokenRepository authTokenRepository;

    // Token-Gültigkeit: 30 Minuten (kannst du bei Bedarf anpassen)
    private final Duration tokenLifetime = Duration.ofMinutes(30);

    public TokenService(AuthTokenRepository authTokenRepository) {
        this.authTokenRepository = authTokenRepository;
    }

    // neues Token für einen Benutzer erzeugen und in der DB speichern
    public AuthToken createTokenForUser(User user) {
        String value = UUID.randomUUID().toString();
        Instant expiresAt = Instant.now().plus(tokenLifetime);

        AuthToken token = new AuthToken();
        token.setValue(value);
        token.setUser(user);
        token.setExpiresAt(expiresAt);
        token.setRoles("USER"); // einfache Standard-Rolle

        // wird jetzt in PostgreSQL gespeichert, nicht mehr nur im Arbeitsspeicher
        return authTokenRepository.save(token);
    }

    // Token prüfen (existiert? abgelaufen?)
    public Optional<AuthToken> verify(String value) {
        if (value == null || value.isBlank()) {
            return Optional.empty();
        }

        Optional<AuthToken> tokenOpt = authTokenRepository.findById(value);
        if (tokenOpt.isEmpty()) {
            return Optional.empty();
        }

        AuthToken token = tokenOpt.get();
        if (token.getExpiresAt().isBefore(Instant.now())) {
            System.out.println("Token expired: " + token.getExpiresAt() + " vs " + Instant.now());
            // abgelaufenes Token direkt löschen
            authTokenRepository.delete(token);
            return Optional.empty();
        }

        return Optional.of(token);
    }

    // Token ungültig machen (z.B. beim Logout)
    public void invalidate(String value) {
        if (value == null || value.isBlank()) {
            return;
        }
        authTokenRepository.deleteById(value);
    }
}
