package com.sep.sep_backend.userVocabulary;

import com.sep.sep_backend.user.User;
import com.sep.sep_backend.achievements.AchievementService;
import com.sep.sep_backend.vocabulary.Vocabulary;
import com.sep.sep_backend.vocabulary.VocabularyRepository;
import org.springframework.stereotype.Service;
import com.sep.sep_backend.user.UserRepository;

import java.util.List;

@Service
public class UserVocabularyService {
    private final UserVocabularyRepository userVocabularyRepository;
    private final UserRepository userRepository;
    private final VocabularyRepository vocabularyRepository;
    private final AchievementService achievementService;

    public UserVocabularyService(UserVocabularyRepository userVocabularyRepository, UserRepository userRepository,
            VocabularyRepository vocabularyRepository, AchievementService achievementService) {
        this.userVocabularyRepository = userVocabularyRepository;
        this.userRepository = userRepository;
        this.vocabularyRepository = vocabularyRepository;
        this.achievementService = achievementService;
        //
    }
    //

    // Diese Methode markiert für einen Nutzer, dass er eine Vokabel gelernt hat.
    // Dafür nimmt sie eine userID vom Typ Long
    // und auch die vocabularyID, um die Vokabel anzupassen. Die Methode wird
    // aktuell nur vom MultipleChoiceService benutzt,
    // aber sie eignet sich auch für andere Aufgabentypen.
    public void markVocabularyAsLearned(Long userID, Long vocabularyID, String language) {
        // Schauen, ob der User und die Vokabel überhaupt existieren.
        UserVocabulary userVocab = userVocabularyRepository
                .findByUser_IdAndVocabulary_vocabularyIdAndLanguage(userID, vocabularyID, language)
                .orElseGet(() -> {

                    User user = userRepository.findById(userID)
                            .orElseThrow(() -> new RuntimeException("User nicht gefunden"));
                    Vocabulary vocab = vocabularyRepository.findById(vocabularyID)
                            .orElseThrow(() -> new RuntimeException("Vokabel nicht gefunden"));

                    UserVocabulary newEntry = new UserVocabulary();
                    newEntry.setUser(user);
                    newEntry.setVocabulary(vocab);
                    newEntry.setLanguage(language);
                    return newEntry;
                });
        // Auf True setzen.
        userVocab.setLearned(true);
        userVocabularyRepository.save(userVocab);
        //

        // Achievement Check
        int count = (int) userVocabularyRepository.countByUserIdAndLearned(userID, true);
        achievementService.checkVocab(userID, count);
    }

    // Methode nimmt eine userID vom Typ Long und findet alle Vokabeln die vom User
    // gelernt worden sind.
    public List<Vocabulary> getLearnedVocabularies(Long userId, String language) {
        if (language != null && !language.isEmpty()) {
            return userVocabularyRepository.findLearnedVocabulariesByUserIdAndLanguage(userId, language);
        }
        return userVocabularyRepository.findLearnedVocabulariesByUserId(userId);
    }
}
