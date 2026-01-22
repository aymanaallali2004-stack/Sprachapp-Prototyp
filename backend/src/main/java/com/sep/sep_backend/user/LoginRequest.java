package com.sep.sep_backend.user;

/**
 * Request-DTO für den Login.
 * Enthält Benutzername und Passwort (vom Client).
 */
public class LoginRequest {

    private String username;
    private String password; // Klartext vom Client

    public LoginRequest() {
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
