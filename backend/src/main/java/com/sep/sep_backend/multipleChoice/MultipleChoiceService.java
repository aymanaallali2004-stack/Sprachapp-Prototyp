package com.sep.sep_backend.multipleChoice;

import com.sep.sep_backend.vocabulary.Vocabulary;
import com.sep.sep_backend.vocabulary.VocabularyRepository;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;
import java.util.*;
import com.sep.sep_backend.userVocabulary.UserVocabularyService;

@Service
public class MultipleChoiceService {

    private final VocabularyRepository vocabularyRepository;

    private UserVocabularyService userVocabularyService;

    public MultipleChoiceService(VocabularyRepository vocabularyRepository,
            @Lazy UserVocabularyService userVocabularyService) {
        this.vocabularyRepository = vocabularyRepository;
        this.userVocabularyService = userVocabularyService;
    }

    public Vocabulary loadRandomVocabulary(String difficulty) {
        return vocabularyRepository.findRandomByDifficultyAndIsPhrase(difficulty, false);
    }

    public List<Vocabulary> loadVocabularies(String correctAnswer, String difficulty, String language,
            boolean isPhrase) {

        List<Vocabulary> theVocs = vocabularyRepository.findAllVocabularyByDifficultyAndIsPhrase(difficulty, isPhrase);
        List<Vocabulary> falseVocs = new ArrayList<>();

        for (Vocabulary voc : theVocs) {
            String wordToCheck = "French".equals(language) ? voc.getFrenchWord() : voc.getEnglishWord();
            if (!Objects.equals(wordToCheck, correctAnswer)) {
                falseVocs.add(voc);
            }
        }

        Collections.shuffle(falseVocs);

        Vocabulary rightVoc = new Vocabulary();

        for (Vocabulary theVoc : theVocs) {
            String wordToCheck = "French".equals(language) ? theVoc.getFrenchWord() : theVoc.getEnglishWord();
            if (Objects.equals(wordToCheck, correctAnswer)) {
                rightVoc = theVoc;
            }
        }

        List<Vocabulary> answerPool = new ArrayList<>();
        answerPool.add(rightVoc);
        answerPool.add(falseVocs.get(1));
        answerPool.add(falseVocs.get(2));

        Collections.shuffle(answerPool);

        return answerPool;
    }

    public MultipleChoiceResultDTO checkAnswer(
            Long userID,
            Long vocabularyID,
            String rightAnswer,
            int index,
            List<List<String>> clicked,
            List<String> options,
            String language) {

        if (clicked.size() <= index || clicked.get(index).isEmpty()) {
            return new MultipleChoiceResultDTO(false, "Wähle eine Antwort aus!");
        }

        List<String> selected = clicked.get(index);

        List<String> falseOptions = options.stream()
                .filter(opt -> !opt.equals(rightAnswer))
                .toList();

        boolean correct = selected.containsAll(falseOptions)
                && !selected.contains(rightAnswer);

        if (correct) {
            userVocabularyService.markVocabularyAsLearned(userID, vocabularyID, language);
        }
        return new MultipleChoiceResultDTO(correct, correct ? "Super" : "Versuche es nochmal!");

    }
}
