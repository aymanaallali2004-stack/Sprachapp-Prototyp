package com.sep.sep_backend.multipleChoice;

import com.sep.sep_backend.vocabulary.Vocabulary;
import com.sep.sep_backend.vocabulary.VocabularyRepository;
import org.springframework.stereotype.Service;
import java.util.*;

@Service
public class MultipleChoiceService {

    private final VocabularyRepository vocabularyRepository;

    public MultipleChoiceService(VocabularyRepository vocabularyRepository) {
        this.vocabularyRepository = vocabularyRepository;
    }

    public Vocabulary loadRandomVocabulary(String difficulty) {
        return vocabularyRepository.findRandomByDifficulty(difficulty);
    }

    public List<Vocabulary> loadVocabularies(String correctAnswer, String difficulty) {

        List<Vocabulary> theVocs = vocabularyRepository.findVocabularyByDifficulty(difficulty);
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
                rightVoc = new Vocabulary(theVoc);
            }
        }

        List<Vocabulary> answerPool = new ArrayList<>();
        answerPool.add(rightVoc);
        answerPool.add(falseVocs.get(1));
        answerPool.add(falseVocs.get(2));

        Collections.shuffle(answerPool);

        return answerPool;
    }

    public MultipleChoiceResultDTO checkAnswer(String rightAnswer,
                               int index,
                               List<List<String>> clicked,
                               List<String> options) {
        /*
        System.out.println("=== DEBUG START ===");
        System.out.println("rightAnswer = [" + rightAnswer + "]");
        System.out.println("index = " + index);
        System.out.println("options = " + options);
        System.out.println("clicked.size = " + (clicked == null ? "null" : clicked.size()));
        System.out.println("clicked = " + clicked);
        */
        if (clicked != null && clicked.size() > index) {
            System.out.println("clicked[index] = " + clicked.get(index));
        }
        System.out.println("=== DEBUG END ===");

        if (clicked.size() <= index || clicked.get(index).isEmpty()) {
            return new MultipleChoiceResultDTO(false, "Wähle eine Antwort aus!");
        }

        List<String> selected = clicked.get(index);

        List<String> falseOptions = options.stream()
                .filter(opt -> !opt.equals(rightAnswer))
                .toList();

        boolean correct =
                selected.containsAll(falseOptions)
                        && !selected.contains(rightAnswer);

        return new MultipleChoiceResultDTO(correct, correct ? "Super" : "Versuche es nochmal!");
    }
}
