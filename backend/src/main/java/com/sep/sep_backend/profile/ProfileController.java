package com.sep.sep_backend.profile;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/profile")
@CrossOrigin(origins = "http://localhost:4200")
public class ProfileController {

    @GetMapping
    public ProfileDto getProfile() {

        // später echte Daten aus DB
        return new ProfileDto(
                "Ivan",          // firstName
                "Dimi",          // lastName
                "Aqweivan12313", // username
                "test Text.",      // bio text
                5,                  // level
                150,            // current xp
                200,            // level xp
                200             // lerned words
        );
    }
}
