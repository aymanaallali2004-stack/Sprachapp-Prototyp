package com.sep.sep_backend.user;

import java.time.Instant;
import java.util.Set;

public class AuthToken {

    private final String value;
    private final Long userId;
    private final Set<String> roles;
    private final Instant expiresAt;

    public AuthToken(String value, Long userId, Set<String> roles, Instant expiresAt) {
        this.value = value;
        this.userId = userId;
        this.roles = roles;
        this.expiresAt = expiresAt;
    }

    public String getValue() {
        return value;
    }

    public Long getUserId() {
        return userId;
    }

    public Set<String> getRoles() {
        return roles;
    }

    public Instant getExpiresAt() {
        return expiresAt;
    }
}
