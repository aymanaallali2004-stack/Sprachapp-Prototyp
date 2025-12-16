package com.sep.sep_backend.profile;

import com.sep.sep_backend.levelsystem.LevelConfig;
import com.sep.sep_backend.user.User;
import com.sep.sep_backend.user.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/api/profile")
@CrossOrigin(origins = "http://localhost:4200")
public class ProfileController {

    private final UserService userService;

    public ProfileController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping
    public ProfileDto getProfile(@RequestAttribute(value = "authUserId", required = false) Long userId) {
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
        } else if (xpToNextLevel > 0) {
            currentXp = Math.min(currentXp, xpToNextLevel - 1);
        }

        int totalXp = Math.max(0, user.getTotalXp());
        int learnedWords = Math.max(0, user.getLearnedWords());

        return new ProfileDto(
                user.getFirstName(),       // firstName
                user.getLastName(),        // lastName
                user.getUsername(),        // username
                "Noch keine Bio hinterlegt.", // bio text
                user.getLevel(),                         // level
                user.getCurrentXp(),                         // current xp
                xpToNextLevel,                      // level xp
                totalXp,
                learnedWords                          // lerned words
        );

    }

    private static String nullToEmpty(String s) {
        return s == null ? "" : s;
    }

    private static int clamp(int value, int min, int max) {
        return Math.max(min, Math.min(max, value));
    }
}
