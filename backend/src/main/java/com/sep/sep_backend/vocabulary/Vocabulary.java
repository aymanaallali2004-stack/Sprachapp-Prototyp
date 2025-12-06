package com.sep.sep_backend.vocabulary;

import com.sep.sep_backend.UserVocabulary.UserVocabulary;
import com.sep.sep_backend.courseVocabulary.CourseVocabulary;
import jakarta.persistence.*;

import java.util.List;

@Entity
public class Vocabulary {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private long vocabularyId;
    private String germanWord;
    private String englishWord;
    private String difficulty;

    public Vocabulary() {}

    public Vocabulary( String germanWord, String englishWord, String difficulty) {

        this.germanWord=germanWord;
        this.englishWord=englishWord;
        this.difficulty=difficulty;

    }

    @OneToMany(mappedBy = "vocabulary")
    private List<UserVocabulary> userVocabularies;

    @OneToMany(mappedBy = "vocabulary")
    private List<CourseVocabulary> courseVocabularies;


    public long getVocabularyId() {
        return this.vocabularyId;
    }

    public void setVocabularyId(long vocabularyId) {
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
