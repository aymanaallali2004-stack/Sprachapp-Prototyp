package com.sep.sep_backend.levelsystem;

import com.sep.sep_backend.user.User;
import com.sep.sep_backend.user.UserService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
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
    public LevelProgress addXp(@RequestParam int amount, HttpServletRequest request) {
        Long userId = (Long) request.getAttribute("authUserId");
        if (userId == null) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Nicht eingeloggt");
        }
        if (amount <= 0) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "amount must be > 0");
        }

        User user = userService.getById(userId);

        LevelProgress result = levelSystemService.addXp(
                user.getLevel(),
                user.getCurrentXp(),
                amount
        );

        user.setLevel(result.newLevel());
        user.setCurrentXp(result.newCurrentXp());
        user.setTotalXp(user.getTotalXp() + amount);

        userService.save(user); // you add this method (next step)

        return result;
    }
}
