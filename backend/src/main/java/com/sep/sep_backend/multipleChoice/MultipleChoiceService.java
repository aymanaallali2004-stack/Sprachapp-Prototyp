package com.sep.sep_backend.multipleChoice;

import com.sep.sep_backend.vocabulary.Vocabulary;
import com.sep.sep_backend.vocabulary.VocabularyRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MultipleChoiceService {

    private final VocabularyRepository vocabularyRepository;

    public MultipleChoiceService(VocabularyRepository vocabularyRepository) {
        this.vocabularyRepository = vocabularyRepository;
    }

    public List<Vocabulary> loadVocabularies(String difficulty) {
        return vocabularyRepository.findVocabularyByDifficulty(difficulty);
    }
}
