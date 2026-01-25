package com.sep.sep_backend.vocabulary;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
public class VocabularyDTO {
    private long vocabularyId;
    private String germanWord;
    private String englishWord;
    private String frenchWord;
    private String difficulty;

    public VocabularyDTO(Vocabulary voc) {
        this.vocabularyId = voc.getVocabularyId();
        this.germanWord = voc.getGermanWord();
        this.englishWord = voc.getEnglishWord();
        this.frenchWord = voc.getFrenchWord();
        this.difficulty = voc.getDifficulty();
    }
}
