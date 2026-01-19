package com.sep.sep_backend.profile;

import com.sep.sep_backend.user.User;
import com.sep.sep_backend.user.UserRepository;
import org.springframework.stereotype.Service;

@Service
public class ProfileService {
    private final UserRepository userRepository;

    public ProfileService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    // Nimmt zwei Parameter entgegen, einmal Long-Wert und einen String. Einmal die UserID um zu schauen, ob der User existiert
    // und den String der dann als neuer Wert für firstname benutzt wird.
    public void changeFirstname(Long userID, String firstname) {
        User user = userRepository.findById(userID)
                .orElseThrow(() -> new IllegalArgumentException("User nicht gefunden"));
        user.setFirstName(firstname);
        userRepository.save(user);
    }

    // Nimmt zwei Parameter entgegen, einmal Long-Wert und einen String. Einmal die UserID um zu schauen, ob der User existiert
    // und den String der dann als neuer Wert für lastname benutzt wird.
    public void changeLastname(Long userID, String lastName) {
        User user = userRepository.findById(userID)
                .orElseThrow(() -> new IllegalArgumentException("User wurde nicht gefunden!"));
        user.setLastName(lastName);
        userRepository.save(user);
    }

    // Nimmt zwei Parameter entgegen, einmal Long-Wert und einen String. Einmal die UserID um zu schauen, ob der User existiert
    // und den String der dann als neuer Wert für username benutzt wird.
    public void changeUsername(Long userID, String userName) {
        User user = userRepository.findById(userID)
                .orElseThrow(() -> new IllegalArgumentException("User wurde nicht gefunden"));
        if (user.getUsername().equals(userName)) {
            return;
        }
        if(userRepository.existsByUsername(userName)) {
            throw new RuntimeException("Der Nutzername existiert bereits!");
        }
        else {
            user.setUsername(userName);
            userRepository.save(user);
        }
    }

    // Nimmt zwei Parameter entgegen, einmal Long-Wert und einen String. Einmal die UserID um zu schauen, ob der User existiert
    // und den String der dann als neuer Wert für bio benutzt wird.
    public void changeBio(Long userID, String bio) {
        User user = userRepository.findById(userID)
                .orElseThrow(() -> new IllegalArgumentException("User wurde nicht gefunden!"));
        user.setBio(bio);
        userRepository.save(user);
    }
}
