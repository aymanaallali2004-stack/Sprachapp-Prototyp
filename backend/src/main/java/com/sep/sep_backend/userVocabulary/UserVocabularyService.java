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

    /**
     * Diese Methode nimmt die ID eines Users und die einer Vokabel auf.
     * Anhand dieser Parameter wird dann eine Vokabel für einen User als gelernt
     * markiert.
     * 
     * @param userID       Long
     * @param vocabularyID Long
     */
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

    /**
     * Diese Methode gibt alle gelernten Vokabeln eines Users wieder.
     * 
     * @param userId Long
     * @return List<Vocabulary> Gelernte Vokabeln
     */
    public List<Vocabulary> getLearnedVocabularies(Long userId, String language) {
        if (language != null && !language.isEmpty()) {
            return userVocabularyRepository.findLearnedVocabulariesByUserIdAndLanguage(userId, language);
        }
        return userVocabularyRepository.findLearnedVocabulariesByUserId(userId);
    }
}
