package com.sep.sep_backend.vocabulary;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

@Service
public class VocabularyService {

    private final VocabularyRepository repo;

    @Autowired
    public VocabularyService(VocabularyRepository repo) {
        this.repo=repo;
    }

    /**
     * Diese Methode gibt eine zufällige Vokabel zurück, diese Vokabel wird danach gefiltert,
     * ob es ein Satz ist oder nicht und, welchen Schwierigkeitsgrad es hat.
     * @param difficulty String
     * @param isPhrase boolean
     * @return Vocabulary
     */
    public Vocabulary loadRandomVocabulary(String difficulty, boolean isPhrase) {
        return repo.findRandomByDifficultyAndIsPhrase(difficulty, isPhrase);
    }

    /**
     * Diese Methode lädt Vokabeln in einen Antwort-Pool, dabei nimmt sie ein Parameter mit der richtigen Antwort und Kriterien,
     * ob es ein Satz ist oder nicht und welche Schwierigkeit es hat. Die richtige Antwort ist dann auch im Antwort-Pool enthalten.
     * @param correctAnswer String
     * @param difficulty boolean
     * @param isPhrase boolean
     * @return List<Vocabulary>
     */
    public List<Vocabulary> loadVocabularies(String correctAnswer, String difficulty, boolean isPhrase) {

        List<Vocabulary> theVocs = repo.findAllVocabularyByDifficultyAndIsPhrase(difficulty, isPhrase);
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

    /**
     * Diese Methode lädt einen Antwort-Pool von Antwortmöglichkeiten für die SingleChoice-Objekte,
     * sie nimmt ebenfalls die korrekte Antwort in Form eines String auf,
     * die Schwierigkeit anhand eines Strings und, ob die Vokabel ein Satz oder nicht ist.
     * @param correctAnswer String
     * @param difficulty String
     * @param isPhrase boolean
     * @return list<Vocabulary>
     */
    public List<Vocabulary> loadVocabularyForSingleChoice(String correctAnswer,String difficulty, boolean isPhrase) {

        List<Vocabulary> theVocs = repo.findAllVocabularyByDifficultyAndIsPhrase(difficulty, isPhrase);
        List<Vocabulary> falseVocs = new ArrayList<>();
        for (Vocabulary voc : theVocs) {
            if (!Objects.equals(voc.getEnglishWord(), correctAnswer)) {
                falseVocs.add(voc);
            }
        }
        Collections.shuffle(falseVocs);
        List<Vocabulary> answerPool = new ArrayList<>();
        answerPool.add(falseVocs.get(0));
        answerPool.add(falseVocs.get(1));
        answerPool.add(falseVocs.get(2));
        answerPool.add(falseVocs.get(3));

        return answerPool;
    }
}
