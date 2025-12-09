 package com.sep.sep_backend.userVocabulary;

import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserVocabularyController {

    private final UserVocabularyRepository vocabularyRepo;

    public UserVocabularyController(UserVocabularyRepository vocabularyRepo) {
        this.vocabularyRepo = vocabularyRepo;
    }
}
