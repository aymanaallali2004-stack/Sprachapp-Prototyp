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

    public AuthController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody RegisterRequest request) {
        try {
            userService.register(request);
            // 201 = Created
            return ResponseEntity.status(HttpStatus.CREATED).build();
        } catch (IllegalArgumentException e) {
            // z.B. Username schon vergeben
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // um Username sofort zu prüfen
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
            User user = userService.authenticate(request);
            // Minimal-Response ohne Token (später JWT nachrüsten)
            return ResponseEntity.ok().body("OK");
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(e.getMessage());
        }
    }

}
