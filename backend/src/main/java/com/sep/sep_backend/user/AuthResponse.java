package com.sep.sep_backend.user;

import java.time.Instant;

/**
 * Antwort-DTO für den Login.
 * Enthält das Auth-Token sowie grundlegende Benutzerdaten.
 */
public class AuthResponse {

    private String token;
    private Instant expiresAt;
    private Long userId;
    private String username;
    private String firstName;
    private String lastName;

    public AuthResponse() {
    }

    /**
     * Erstellt eine AuthResponse aus einem AuthToken.
     *
     * @param token Das AuthToken, aus dem alle Werte übernommen werden
     */
    public AuthResponse(AuthToken token) {
        this.token = token.getValue();
        this.expiresAt = token.getExpiresAt();
        this.userId = token.getUser().getId();
        this.username = token.getUser().getUsername();
        this.firstName = token.getUser().getFirstName();
        this.lastName = token.getUser().getLastName();
    }

    public String getToken() {
        return token;
    }
    public void setToken(String token) {
        this.token = token;
    }

    public Instant getExpiresAt() {
        return expiresAt;
    }
    public void setExpiresAt(Instant expiresAt) {
        this.expiresAt = expiresAt;
    }

    public Long getUserId() {
        return userId;
    }
    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public String getUsername() {
        return username;
    }
    public void setUsername(String username) {
        this.username = username;
    }

    public String getFirstName() {
        return firstName;
    }
    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }
    public void setLastName(String lastName) {
        this.lastName = lastName;
    }
}
