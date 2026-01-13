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
}
