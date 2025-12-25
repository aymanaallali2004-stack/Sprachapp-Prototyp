package com.sep.sep_backend.levelsystem;

import com.sep.sep_backend.user.User;
import com.sep.sep_backend.user.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/api/level")
@CrossOrigin(origins = "http://localhost:4200")
public class LevelSystemController {

    private final UserService userService;
    private final LevelSystemService levelSystemService;

    public LevelSystemController(UserService userService, LevelSystemService levelSystemService) {
        this.userService = userService;
        this.levelSystemService = levelSystemService;
    }


    @PostMapping("/xp")
    @Transactional
    public ResponseEntity<LevelProgress> addXp(
            @RequestParam(name = "amount") Integer amount,
            @RequestAttribute(value = "authUserId", required = false) Long userId
    ) {
        if (userId == null) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Nicht eingeloggt");
        }
        if (amount == null || amount <= 0) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "amount must be > 0");
        }

        final User user;
        try {
            user = userService.getById(userId);
        } catch (IllegalArgumentException e) {

            throw new ResponseStatusException(HttpStatus.NOT_FOUND, e.getMessage());
        }

        final LevelProgress result;
        try {
            result = levelSystemService.addXp(user.getLevel(), user.getCurrentXp(), amount);
        } catch (IllegalArgumentException e) {
            // wenn negative xp/level
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, e.getMessage());
        }

        user.setLevel(result.newLevel());
        user.setCurrentXp(result.newCurrentXp());
        user.setTotalXp(safeAddInt(user.getTotalXp(), amount));

        userService.save(user);

        return ResponseEntity.ok(result);
    }

    private static int safeAddInt(int a, int b) {
        long sum = (long) a + (long) b;
        if (sum > Integer.MAX_VALUE) return Integer.MAX_VALUE;
        if (sum < Integer.MIN_VALUE) return Integer.MIN_VALUE;
        return (int) sum;
    }
}
