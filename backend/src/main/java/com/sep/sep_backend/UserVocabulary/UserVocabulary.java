package com.sep.sep_backend.UserVocabulary;

import com.sep.sep_backend.user.User;
import com.sep.sep_backend.vocabulary.Vocabulary;
import jakarta.persistence.*;

@Entity
public class UserVocabulary {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private long UserVocabularyId;

    @ManyToOne
    @JoinColumn(name = "vocabularyID", nullable = false)
    private Vocabulary vocabulary;

    @ManyToOne
    @JoinColumn(name = "userID", nullable = false)
    private User user;

    public long getUserVocabularyId() {
        return UserVocabularyId;
    }

    public void setUserVocabularyId(long userVocabularyId) {
        UserVocabularyId = userVocabularyId;
    }
}
