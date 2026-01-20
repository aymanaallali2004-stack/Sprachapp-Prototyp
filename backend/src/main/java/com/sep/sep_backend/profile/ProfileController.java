package com.sep.sep_backend.profile;

import com.sep.sep_backend.levelsystem.LevelConfig;
import com.sep.sep_backend.levelsystem.LevelProgress;
import com.sep.sep_backend.levelsystem.LevelSystemService;
import com.sep.sep_backend.user.User;
import com.sep.sep_backend.user.UserService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.transaction.annotation.Transactional;

/**
 * REST-Controller für das Benutzerprofil.
 *
 * <p>
 * Hier kommt das Profil (Basisdaten) und optional das Profilbild. Das
 * Profilbild liegt unter
 * <code>/api/profile/image</code> und ist nur für den eingeloggten User
 * verfügbar.
 * </p>
 */
@RestController
@RequestMapping("/api/profile")
@CrossOrigin(origins = "http://localhost:4200")
public class ProfileController {

    private final UserService userService;
    private final ProfileImageService profileImageService;

    private final ProfileService profileService;
    private final LevelSystemService levelSystemService;

    public ProfileController(UserService userService, ProfileImageService profileImageService, ProfileService profileService,
                             LevelSystemService levelSystemService) {
        this.userService = userService;
        this.profileImageService = profileImageService;
        this.profileService = profileService;
        this.levelSystemService = levelSystemService;
    }

    @GetMapping
    public ProfileDto getProfile(HttpServletRequest request) {

        Long userId = (Long) request.getAttribute("authUserId");
        if (userId == null) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Nicht eingeloggt");
        }

        final User user;
        try {
            user = userService.getById(userId);
        } catch (IllegalArgumentException e) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, e.getMessage());
        }

        int level = clamp(user.getLevel(), LevelConfig.START_LEVEL, LevelConfig.MAX_LEVEL);
        boolean maxLevel = LevelConfig.isMaxLevel(level);

        int xpToNextLevel = LevelConfig.xpNeededForNextLevel(level);

        int currentXp = Math.max(0, user.getCurrentXp());
        if (maxLevel) {
            currentXp = 0;
            xpToNextLevel = 0;
        }

        int totalXp = Math.max(0, user.getTotalXp());
        int learnedWords = Math.max(0, user.getLearnedWords());

        System.out.println("Serving Profile for User: " + user.getUsername());
        System.out.println("  Bio: " + user.getBio());
        System.out.println("  Level: " + user.getLevel());
        System.out.println("  CurrentXP (raw): " + user.getCurrentXp());
        System.out.println("  CurrentXP (clamped): " + currentXp);

        return new ProfileDto(
                user.getId(),
                user.getFirstName(), // firstName
                user.getLastName(), // lastName
                user.getUsername(), // username
                user.getBio() != null ? user.getBio() : "Noch keine Bio hinterlegt.", // bio text
                user.getLevel(), // level
                currentXp, // current xp (clamped)
                xpToNextLevel, // level xp
                totalXp, // total xp (clamped)
                learnedWords // learned words (clamped)
        );

    }

    private static int clamp(int value, int min, int max) {
        return Math.max(min, Math.min(max, value));
    }

    // Profilbild Upload (multipart/form-data)
    @PostMapping(path = "/image", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void uploadProfileImage(
            HttpServletRequest request,
            @RequestParam("file") MultipartFile file) {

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

    // Test 5 XP hinzufügen
    @PostMapping(path = "/test-xp")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Transactional
    public void addTestXp(HttpServletRequest request) {

        Long userId = (Long) request.getAttribute("authUserId");
        if (userId == null) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Nicht eingeloggt");
        }

        User user;
        try {
            user = userService.getById(userId);
        } catch (IllegalArgumentException e) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, e.getMessage());
        }

        // wir benutzen LevelSystemService um xp hinzuzufügen
        LevelProgress result = levelSystemService.addXp(user.getLevel(), user.getCurrentXp(), 5);

        user.setLevel(result.newLevel());
        user.setCurrentXp(result.newCurrentXp());
        user.setTotalXp(user.getTotalXp() + 5);

        // Speichern
        userService.save(user);
    }

    @PostMapping("/firstname")
    public void changeFirstname(HttpServletRequest request, @RequestBody String firstname) {
        Long userID = (Long) request.getAttribute("authUserId");
        if(userID == null) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Nicht eingeloggt!");
        }
        else profileService.changeFirstname(userID, firstname);
    }

    @PostMapping("/lastname")
    public void changeLastname(HttpServletRequest request,@RequestBody String lastname) {
        Long userID = (Long) request.getAttribute("authUserId");
        if(userID == null) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Nicht eingeloggt!");
        }
        else profileService.changeLastname(userID, lastname);
    }


    @PostMapping("/username")
    public void changeUsername(HttpServletRequest request,@RequestBody String username) {
        Long userID = (Long) request.getAttribute("authUserId");
        try {
            profileService.changeUsername(userID, username);
        } catch (IllegalArgumentException e) {
            // Macht aus dem Fehler einen "400 Bad Request" mit deiner Nachricht
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, e.getMessage());
        }}

    @PostMapping("/bio")
    public void changeBio(HttpServletRequest request,@RequestBody String bio) {
        Long userID = (Long) request.getAttribute("authUserId");
        if(userID == null) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Nicht eingeloggt!");
        }
        else profileService.changeBio(userID, bio);
    }


}
