package com.sep.sep_backend.vocabulary;

import jakarta.persistence.*;

import java.util.List;

@Entity
public class Vocabulary {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private long Id;

    private long vocabularyId;
    private String germanWord;
    private String englishWord;
    private String difficulty;

    public Vocabulary() {}

    public Vocabulary(String germanWord, String englishWord, String difficulty) {

        this.germanWord=germanWord;
        this.englishWord=englishWord;
        this.difficulty=difficulty;

    }

    public long getId() {
        return this.Id;
    }

    public void setId(long Id) {
        this.Id=Id;
    }
    public long getVocabularyId() {
        return this.vocabularyId;
    }

    public  void setVocabularyId(long vocabularyId) {
        this.vocabularyId=vocabularyId;
    }

    public String getGermanWord() {
        return this.germanWord;
    }

    public void setGermanWord(String germanWord) {
        this.germanWord=germanWord;
    }

    public String getEnglishWord() {
        return this.englishWord;
    }

    public void setEnglishWord(String englishWord) {
        this.englishWord=englishWord;
    }

    public String getDifficulty() {
        return this.difficulty;
    }

    public void setDifficulty(String difficulty) {
        this.difficulty=difficulty;
    }
}
