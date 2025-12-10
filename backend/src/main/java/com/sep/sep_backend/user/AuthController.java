package com.sep.sep_backend.user;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

// was macht der controller?
// Controller, der vom Client (Postman/Frontend) die Daten nimmt und den Service aufruft

// damit habe ich einen Endpoint --> POST http://localhost:8080/api/auth/register

// sagt zu Spring --> Das ist eine REST-API-Klasse
@RestController
@CrossOrigin(origins = "http://localhost:4200")
// basis-URL für diese Klasse --> /api/auth
@RequestMapping("/api/auth")
public class AuthController {

    private final UserService userService;
    private final TokenService tokenService;

    public AuthController(UserService userService, TokenService tokenService) {
        this.userService = userService;
        this.tokenService = tokenService;
    }

    // Registrierung
    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody RegisterRequest request) {
        try {
            User user = userService.register(request);
            return ResponseEntity.status(HttpStatus.CREATED).body(user);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // Username-Verfügbarkeit
    @GetMapping("/check-username")
    public ResponseEntity<Boolean> checkUsername(@RequestParam String username) {
        boolean exists = userService.existsUsername(username);
        return ResponseEntity.ok(exists);
    }

    // für Login
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest request) {
        try {
            User user = userService.authenticate(request);
            AuthToken token = tokenService.createTokenForUser(user);
            AuthResponse response = new AuthResponse(token.getValue(), token.getExpiresAt(), user);
            return ResponseEntity.ok(response);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(e.getMessage());
        }
    }

    // Logout: Token invalidieren
    @PostMapping("/logout")
    public ResponseEntity<Void> logout(
            @RequestHeader(name = "X-Auth-Token", required = false) String token
    ) {
        if (token != null && !token.isBlank()) {
            tokenService.invalidate(token);
        }
        return ResponseEntity.noContent().build();
    }
}
