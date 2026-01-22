package com.sep.sep_backend.user;

import org.springframework.stereotype.Service;

import java.time.Duration;
import java.time.Instant;
import java.util.Optional;
import java.util.UUID;

/**
 * Service für das Erzeugen, Prüfen und Invalidieren von Auth-Tokens.
 *
 * <p>Tokens werden in der Datenbank (über AuthTokenRepository) gespeichert
 * und haben eine feste Gültigkeitsdauer.</p>
 */
@Service
public class TokenService {

    private final AuthTokenRepository authTokenRepository;

    // Token-Gültigkeit: 30 Minuten (kannst du bei Bedarf anpassen)
    private final Duration tokenLifetime = Duration.ofMinutes(30);

    /**
     * Erstellt den Service mit dem benötigten Repository.
     *
     * @param authTokenRepository Repository zum Speichern/Löschen von Tokens
     */
    public TokenService(AuthTokenRepository authTokenRepository) {
        this.authTokenRepository = authTokenRepository;
    }

    /**
     * Erzeugt ein neues Token für einen Benutzer und speichert es in der Datenbank.
     *
     * @param user Benutzer, für den das Token erstellt wird
     * @return Das gespeicherte AuthToken
     */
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

    /**
     * Prüft ein Token: existiert es und ist es noch gültig?
     *
     * <p>Wenn das Token abgelaufen ist, wird es aus der Datenbank gelöscht.</p>
     *
     * @param value Token-Wert (z.B. aus dem Header)
     * @return Optional mit gültigem Token, oder Optional.empty() wenn ungültig/abgelaufen
     */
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

    /**
     * Macht ein Token ungültig (z.B. beim Logout), indem es gelöscht wird.
     *
     * @param value Token-Wert
     */
    public void invalidate(String value) {
        if (value == null || value.isBlank()) {
            return;
        }
        authTokenRepository.deleteById(value);
    }
}
