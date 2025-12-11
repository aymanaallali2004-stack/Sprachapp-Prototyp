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

    public List<Vocabulary> loadVocabularies(String difficulty) {
        return vocabularyRepository.findVocabularyByDifficulty(difficulty);
    }

    public List<Vocabulary> loadAnswers(String correctAnswer, String difficulty) {

        List<Vocabulary> theVocs = vocabularyRepository.findVocabularyByDifficulty(difficulty);
        List<Vocabulary> falseVocs = new ArrayList<>();

        for(int i = 0; i<theVocs.size(); i++) {
            if(!Objects.equals(theVocs.get(i).getEnglishWord(), correctAnswer)) {
                falseVocs.add(theVocs.get(i));
            }
        }

        Collections.shuffle(falseVocs);

        int size = Math.min(3, falseVocs.size());
        List<Vocabulary> answersPosibilities = new ArrayList<>(falseVocs.subList(0, size));
        Vocabulary rightVoc = new Vocabulary();

        for(int j=0; j<theVocs.size(); j++) {
            if(Objects.equals(theVocs.get(j).getEnglishWord(), correctAnswer)){
                 rightVoc = new Vocabulary(theVocs.get(j));
            }
        }

        List<Vocabulary> answerPool = new ArrayList<>();
        answerPool.add(rightVoc);
        answerPool.add(falseVocs.get(1));
        answerPool.add(falseVocs.get(2));

        Collections.shuffle(answerPool);

        return answerPool;
    }

    private void ensureResultSize(List<String> result, int index) {
        while (result.size() <= index) {
            result.add("");
        }
    }

    public boolean checkAnswer(String rightAnswer,
                               int index,
                               List<List<String>> clicked,
                               List<String> result,
                               String difficulty) {

        if (clicked.size() <= index || clicked.get(index).isEmpty()) {
            ensureResultSize(result, index);
            result.set(index, "Wähle eine antwort aus!");
            return false;
        }

        List<String> falseAnswers = new ArrayList<>();
        List<Vocabulary> vocs = new ArrayList<>(vocabularyRepository.findVocabularyByDifficulty(difficulty));

        for (int i = 0; i < vocabularyRepository.countByDifficulty(difficulty); i++) {
            if (!vocs.get(i).getEnglishWord().equals(rightAnswer)) {
                falseAnswers.add(vocs.get(i).getEnglishWord());
            }
        }

        boolean allFalseTickedAnswers = falseAnswers.stream()
                .allMatch(opt -> clicked.get(index).contains(opt));

        boolean rightAnswerNotMissing = !clicked.get(index).contains(rightAnswer);

        ensureResultSize(result, index);
        if (allFalseTickedAnswers && rightAnswerNotMissing) {
            result.set(index, "Super");
            return true;
        } else {
            result.set(index, "Versuche es nochmal!");
            return false;
        }
    }
}
