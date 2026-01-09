package com.sep.sep_backend.leaderboard;

import com.sep.sep_backend.user.User;
import com.sep.sep_backend.user.UserService;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

/**
 * REST Controller für die Rangliste.
 */
@RestController
@RequestMapping("/api/leaderboard")
@CrossOrigin(origins = "http://localhost:4200")
public class LeaderboardController {

        private final UserService userService;

        public LeaderboardController(UserService userService) {
                this.userService = userService;
        }

        /**
         * Gibt alle Nutzer sortiert nach Level (absteigend) und totalXp (absteigend)
         * zurück.
         */
        @GetMapping
        public ResponseEntity<List<LeaderboardDTO>> getLeaderboard() {
                return ResponseEntity.ok(userService.getLeaderboard());
        }

        /**
         * Gibt das Profilbild eines Nutzers zurück (für die Rangliste).
         */
        @GetMapping("/{userId}/image")
        public ResponseEntity<byte[]> getUserProfileImage(@PathVariable Long userId) {
                return userService.getUserWithProfileImage(userId)
                                .filter(user -> user.getProfileImage() != null && user.getProfileImage().length > 0)
                                .map(user -> ResponseEntity.ok()
                                                .contentType(MediaType.parseMediaType(
                                                                user.getProfileImageContentType() != null
                                                                                ? user.getProfileImageContentType()
                                                                                : "image/jpeg"))
                                                .body(user.getProfileImage()))
                                .orElse(ResponseEntity.notFound().build());
        }
}
