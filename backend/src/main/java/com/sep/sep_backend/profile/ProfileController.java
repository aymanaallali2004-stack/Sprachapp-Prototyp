package com.sep.sep_backend.profile;

import com.sep.sep_backend.user.User;
import com.sep.sep_backend.user.UserService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.web.multipart.MultipartFile;

/**
 * REST-Controller für das Benutzerprofil.
 *
 * <p>Hier kommt das Profil (Basisdaten) und optional das Profilbild. Das Profilbild liegt unter
 * <code>/api/profile/image</code> und ist nur für den eingeloggten User verfügbar.</p>
 */
@RestController
@RequestMapping("/api/profile")
@CrossOrigin(origins = "http://localhost:4200")
public class ProfileController {

    private final UserService userService;
    private final ProfileImageService profileImageService;

    public ProfileController(UserService userService, ProfileImageService profileImageService) {
        this.userService = userService;
        this.profileImageService = profileImageService;
    }

    @GetMapping
    public ProfileDto getProfile(HttpServletRequest request) {

        Long userId = (Long) request.getAttribute("authUserId");
        if (userId == null) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Nicht eingeloggt");
        }

        // später echte Daten aus DB
        User user = userService.getById(userId);

        return new ProfileDto(
                user.getFirstName(),       // firstName
                user.getLastName(),        // lastName
                user.getUsername(),        // username
                "Noch keine Bio hinterlegt.", // bio text
                1,                         // level (Dummy)
                0,                         // current xp
                100,                       // level xp
                0                          // lerned words
        );
    }

    // Profilbild Upload (multipart/form-data)
    @PostMapping(path = "/image", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void uploadProfileImage(
            HttpServletRequest request,
            @RequestParam("file") MultipartFile file
    ) {

        Long userId = (Long) request.getAttribute("authUserId");
        if (userId == null) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Nicht eingeloggt");
        }

        try {
            profileImageService.saveProfileImage(userId, file);
        } catch (IllegalArgumentException e) {
            // leichte Fehlermeldung, damit Frontend sie direkt anzeigen kann
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, e.getMessage());
        }
    }

    // Profilbild abrufen als Bytes
    @GetMapping(path = "/image")
    public ResponseEntity<byte[]> getProfileImage(HttpServletRequest request) {

        Long userId = (Long) request.getAttribute("authUserId");
        if (userId == null) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Nicht eingeloggt");
        }

        return profileImageService.loadProfileImage(userId)
                .map(img -> ResponseEntity.ok()
                        .contentType(MediaType.parseMediaType(img.getContentType()))
                        // kleine Caching-Info, damit es im Browser nicht komplett wild ist
                        .header("Cache-Control", "no-store")
                        .body(img.getBytes()))
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Kein Profilbild"));
    }

    // Profilbild entfernen
    @DeleteMapping(path = "/image")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteProfileImage(HttpServletRequest request) {

        Long userId = (Long) request.getAttribute("authUserId");
        if (userId == null) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Nicht eingeloggt");
        }

        profileImageService.deleteProfileImage(userId);
    }
}
