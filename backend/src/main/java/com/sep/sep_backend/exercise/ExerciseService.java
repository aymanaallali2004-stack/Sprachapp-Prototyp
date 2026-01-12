package com.sep.sep_backend.exercise;

import com.sep.sep_backend.vocabulary.Vocabulary;
import org.springframework.stereotype.Service;
import com.sep.sep_backend.vocabulary.VocabularyRepository;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

@Service
public class ExerciseService {

    private final ExerciseRepository exerciseRepository;
    private final VocabularyRepository vocabularyRepository;

    public ExerciseService(ExerciseRepository exerciseRepository,
                           VocabularyRepository vocabularyRepository) {
        this.exerciseRepository = exerciseRepository;
        this.vocabularyRepository = vocabularyRepository;
    }

    public Vocabulary loadRandomVocabulary(String difficulty, boolean isPhrase) {
        return vocabularyRepository.findRandomByDifficultyAndIsPhrase(difficulty, isPhrase);
    }

    public List<Vocabulary> loadVocabularies(String correctAnswer, String difficulty, boolean isPhrase) {

        List<Vocabulary> theVocs = vocabularyRepository.findAllVocabularyByDifficultyAndIsPhrase(difficulty, isPhrase);
        List<Vocabulary> falseVocs = new ArrayList<>();

        for (Vocabulary voc : theVocs) {
            if (!Objects.equals(voc.getEnglishWord(), correctAnswer)) {
                falseVocs.add(voc);
            }
        }

        Collections.shuffle(falseVocs);


        Vocabulary rightVoc = new Vocabulary();

        for (Vocabulary theVoc : theVocs) {
            if (Objects.equals(theVoc.getEnglishWord(), correctAnswer)) {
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
}
