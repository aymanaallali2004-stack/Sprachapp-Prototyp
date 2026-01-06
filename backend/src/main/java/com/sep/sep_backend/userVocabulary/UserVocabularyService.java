package com.sep.sep_backend.userVocabulary;

import com.sep.sep_backend.user.User;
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

    public UserVocabularyService(UserVocabularyRepository userVocabularyRepository, UserRepository userRepository, VocabularyRepository vocabularyRepository) {
        this.userVocabularyRepository = userVocabularyRepository;
        this.userRepository = userRepository;
        this.vocabularyRepository = vocabularyRepository;
    }

    public void markVocabularyAsLearned(Long userID, Long vocabularyID) {

        UserVocabulary userVocab = userVocabularyRepository
                .findByUser_IdAndVocabulary_vocabularyId(userID, vocabularyID)
                .orElseGet(() -> {

                    User user = userRepository.findById(userID)
                            .orElseThrow(() -> new RuntimeException("User nicht gefunden"));
                    Vocabulary vocab = vocabularyRepository.findById(vocabularyID)
                            .orElseThrow(() -> new RuntimeException("Vokabel nicht gefunden"));

                    UserVocabulary newEntry = new UserVocabulary();
                    newEntry.setUser(user);
                    newEntry.setVocabulary(vocab);
                    return newEntry;
                });

        userVocab.setLearned(true);
        userVocabularyRepository.save(userVocab);
    }

    public List<Vocabulary> getLearnedVocabularies(Long userId) {
        return userVocabularyRepository.findLearnedVocabulariesByUserId(userId);
    }
}
