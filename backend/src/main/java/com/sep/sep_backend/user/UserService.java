package com.sep.sep_backend.user;

import com.sep.sep_backend.UserVocabulary.UserVocabulary;
import com.sep.sep_backend.vocabulary.Vocabulary;
import org.springframework.stereotype.Service;
import com.sep.sep_backend.UserVocabulary.UserVocabularyRepository;
import com.sep.sep_backend.vocabulary.VocabularyRepository;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

@Service
public class UserService {
    private final UserRepository userRepository;
    private final VocabularyRepository vocabularyRepository;
    private final UserVocabularyRepository userVocabularyRepository;


    public UserService(UserRepository userRepository,
                       VocabularyRepository vocabularyRepository,
                       UserVocabularyRepository userVocabularyRepository) {

        this.userRepository = userRepository;
        this.vocabularyRepository=vocabularyRepository;
        this.userVocabularyRepository=userVocabularyRepository;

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

        User savedUser = userRepository.save(user);

        //Für jeden User/Nutzer bei der Registrierung wird er automatisch mit der UserVocabularyEntity verbunden
        // und erhält Zugriff auf seine eigenen Vokabeln.
        List<Vocabulary> Vocabularies = vocabularyRepository.findVocabularyByDifficulty("easy");

        for (Vocabulary vocs : Vocabularies) {
            UserVocabulary userVocabulary = new UserVocabulary();
            userVocabulary.setUser(savedUser);
            userVocabulary.setVocabulary(vocs);
            userVocabulary.setLearned(false);
            userVocabularyRepository.save(userVocabulary);
        }

        // 4. Speichern
        return savedUser;
    }

    // für Login
    public User authenticate(LoginRequest request) {
        return userRepository.findByUsername(request.getUsername())
                .filter(u -> u.getPasswordHash().equals(request.getPassword())) // später ersetzen durch BCrypt
                .orElseThrow(() -> new IllegalArgumentException("Ungültiger Benutzername oder Passwort."));
    }

    // hilfs Methode um Username sofort zu prüfen
    public boolean existsUsername(String username) {
        return userRepository.existsByUsername(username);
    }

}
