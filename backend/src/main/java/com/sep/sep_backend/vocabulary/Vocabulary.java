package com.sep.sep_backend.vocabulary;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.sep.sep_backend.userVocabulary.UserVocabulary;
import com.sep.sep_backend.courseVocabulary.CourseVocabulary;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Entity
@Getter
@Setter
public class Vocabulary {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private long vocabularyId;
    private String germanWord;
    private String englishWord;
    private String difficulty;
    private boolean isPhrase;

    public Vocabulary() {}

    public Vocabulary(String germanWord, String englishWord, String difficulty, boolean isPhrase) {

        this.germanWord=germanWord;
        this.englishWord=englishWord;
        this.difficulty=difficulty;
        this.isPhrase=isPhrase;

    }

    public Vocabulary(Vocabulary vocabulary){
    }

    @OneToMany(mappedBy = "vocabulary", fetch = FetchType.LAZY)
    @JsonIgnore
    private List<UserVocabulary> userVocabularies;

    @OneToMany(mappedBy = "vocabulary", fetch = FetchType.LAZY)
    @JsonIgnore
    private List<CourseVocabulary> courseVocabularies;
}
