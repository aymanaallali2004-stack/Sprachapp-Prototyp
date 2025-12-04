package com.sep.sep_backend.UserVocabulary;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserVocabularyController {

    private final UserVocabularyRepository vocabularyRepo;

    public UserVocabularyController(UserVocabularyRepository vocabularyRepo) {
        this.vocabularyRepo = vocabularyRepo;
    }
}
