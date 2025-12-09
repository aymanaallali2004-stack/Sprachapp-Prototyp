 package com.sep.sep_backend.userVocabulary;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserVocabularyService {

    private final UserVocabularyRepository repo;

    @Autowired
    public UserVocabularyService(UserVocabularyRepository repo) {
        this.repo=repo;
    }
}
