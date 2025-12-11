package com.sep.sep_backend.user;

import jakarta.persistence.*;
import java.time.Instant;

// Entität für Login-Token, wird in der Datenbank gespeichert (PostgreSQL)
@Entity
@Table(name = "auth_tokens")
public class AuthToken {

    // der eigentliche Token-String (z.B. UUID)
    @Id
    @Column(name = "token_value", length = 100)
    private String value;

    // zu welchem Benutzer gehört dieses Token?
    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    private User user;

    // bis wann ist das Token gültig
    @Column(nullable = false)
    private Instant expiresAt;

    // einfache Rollen-Info als Text, z.B. "USER"
    @Column(nullable = false)
    private String roles;

    public AuthToken() {
    }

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
