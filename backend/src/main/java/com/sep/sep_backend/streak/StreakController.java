package com.sep.sep_backend.streak;

import org.springframework.web.bind.annotation.*;

/**
 * REST-Controller für die Bereitstellung von Streak-bezogenen Endpunkten.
 * Ermöglicht das Abrufen von Streak-Daten und das Registrieren täglicher
 * Aktivitäten.
 */
@RestController
@RequestMapping("/api/streaks")
@CrossOrigin(origins = "http://localhost:4200")
public class StreakController {

    private final StreakService streakService;

    public StreakController(StreakService streakService) {
        this.streakService = streakService;
    }

    // GET /api/streaks/{userId}
    @GetMapping("/{userId}")
    public Streak getStreak(@PathVariable Long userId) {
        return streakService.getStreakForUser(userId);
    }

    @PostMapping("/{userId}/daily")
    public Streak registerDaily(@PathVariable Long userId) {
        return streakService.registerDailyActivity(userId);
    }

}
