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
            // einfache Fehlermeldung zurückgeben (z.B. Benutzername schon vergeben)
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // Username-Verfügbarkeit (für dein Live-Check im Frontend)
    @GetMapping("/check-username")
    public ResponseEntity<String> checkUsername(@RequestParam String username) {
        if (username == null || username.isBlank()) {
            return ResponseEntity.badRequest().body("username required");
        }
        boolean exists = userService.existsUsername(username.trim());
        return exists
                ? ResponseEntity.status(HttpStatus.CONFLICT).body("taken")
                : ResponseEntity.ok("available");
    }

    // für Login
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest request) {
        try {
            // 1. Benutzername + Passwort prüfen
            User user = userService.authenticate(request);

            // 2. Token erzeugen und in der Datenbank speichern
            AuthToken token = tokenService.createTokenForUser(user);

            // 3. Antwort-Objekt bauen (Token + User-Infos)
            AuthResponse response = new AuthResponse(token);

            return ResponseEntity.ok(response);
        } catch (IllegalArgumentException e) {
            // bei falschen Logindaten → 401 (Unauthorized)
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(e.getMessage());
        }
    }

    // Logout: Token invalidieren (optional, aber schön für "Abmelden"-Button)
    @PostMapping("/logout")
    public ResponseEntity<Void> logout(
            @RequestHeader(name = "X-Auth-Token", required = false) String token
    ) {
        if (token != null && !token.isBlank()) {
            tokenService.invalidate(token);
        }
        // im Frontend wird das Token zusätzlich aus dem Storage gelöscht
        return ResponseEntity.noContent().build();
    }
}
