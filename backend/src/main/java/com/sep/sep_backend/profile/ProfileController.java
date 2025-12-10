package com.sep.sep_backend.profile;

import com.sep.sep_backend.user.User;
import com.sep.sep_backend.user.UserService;
import jakarta.servlet.http.HttpServletRequest;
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
}
