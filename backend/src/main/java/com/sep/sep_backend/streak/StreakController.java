package com.sep.sep_backend.streak;

import org.springframework.web.bind.annotation.*;

/**
 * REST controller for exposure of streak-related endpoints.
 * Allows fetching streak data and registering daily activity.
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
