package com.sep.sep_backend.user;

import jakarta.persistence.*;
import java.time.Instant;

/**
 * JPA-Entität für Authentifizierungs-Tokens.
 * Wird in der Datenbank gespeichert und einem Benutzer zugeordnet.
 */
@Entity
@Table(name = "auth_tokens")
public class AuthToken {

    /**
     * Der eigentliche Token-Wert (z.B. UUID) als Primärschlüssel.
     */
    @Id
    @Column(name = "token_value", length = 100)
    private String value;

    /**
     * Benutzer, zu dem dieses Token gehört.
     */
    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    private User user;

    /**
     * Zeitpunkt, bis wann das Token gültig ist.
     */
    @Column(nullable = false)
    private Instant expiresAt;

    /**
     * Rolleninformation als Text (z.B. "USER").
     */
    @Column(nullable = false)
    private String roles;

    public AuthToken() {
    }

    /**
     * Erstellt ein neues AuthToken.
     *
     * @param value     Token-Wert
     * @param user      Zugehöriger Benutzer
     * @param expiresAt Ablaufzeitpunkt des Tokens
     * @param roles     Rollen als String (z.B. "USER")
     */
    public AuthToken(String value, User user, Instant expiresAt, String roles) {
        this.value = value;
        this.user = user;
        this.expiresAt = expiresAt;
        this.roles = roles;
    }

    public String getValue() {
        return value;
    }
    public void setValue(String value) {
        this.value = value;
    }

    public User getUser() {
        return user;
    }
    public void setUser(User user) {
        this.user = user;
    }

    public Instant getExpiresAt() {
        return expiresAt;
    }
    public void setExpiresAt(Instant expiresAt) {
        this.expiresAt = expiresAt;
    }

    public String getRoles() {
        return roles;
    }
    public void setRoles(String roles) {
        this.roles = roles;
    }
}
