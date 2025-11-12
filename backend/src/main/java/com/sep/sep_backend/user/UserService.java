package com.sep.sep_backend.user;

import org.springframework.stereotype.Service;

@Service
public class UserService {
    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }
    public User register(RegisterRequest request) {
        // 1. Username prüfen
        if (userRepository.existsByUsername(request.getUsername())) {
            throw new IllegalArgumentException("Der Benutzername ist bereits vergeben.");
        }
        // 3. User Objekt erstellen
        User user = new User(
                request.getFirstName(),
                request.getLastName(),
                request.getPassword(),
                request.getUsername()
        );

        // 4. Speichern
        return userRepository.save(user);
    }

    // hilfs Methode um Username sofort zu prüfen
    public boolean existsUsername(String username) {
        return userRepository.existsByUsername(username);
    }

}
