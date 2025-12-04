package com.sep.sep_backend.vocabulary;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class VocabularyService {

    private final VocabularyRepository repo;

    @Autowired
    public VocabularyService(VocabularyRepository repo) {
        this.repo=repo;
    }
}
