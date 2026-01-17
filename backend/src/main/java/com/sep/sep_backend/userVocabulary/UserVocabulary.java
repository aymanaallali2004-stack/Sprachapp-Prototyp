package com.sep.sep_backend.userVocabulary;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.sep.sep_backend.user.User;
import com.sep.sep_backend.vocabulary.Vocabulary;
import jakarta.persistence.*;

@Entity
public class UserVocabulary {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long userVocabularyId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JsonIgnore
    @JoinColumn(name = "vocabularyID", nullable = false)
    private Vocabulary vocabulary;

    @ManyToOne(fetch = FetchType.LAZY)
    @JsonIgnore
    @JoinColumn(name = "userID", nullable = false)
    private User user;

    private boolean learned;

    @Column(name = "language")
    private String language;

    public String getLanguage() {
        return language;
    }

    public void setLanguage(String language) {
        this.language = language;
    }

    public long getUserVocabularyId() {
        return userVocabularyId;
    }

    public void setUserVocabularyId(long userVocabularyId) {
        this.userVocabularyId = userVocabularyId;
    }

    public Vocabulary getVocabulary() {
        return this.vocabulary;
    }

    public void setVocabulary(Vocabulary vocabulary) {
        this.vocabulary = vocabulary;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public boolean isLearned() {
        return this.learned;
    }

    public void setLearned(boolean learned) {
        this.learned = learned;
    }

}
