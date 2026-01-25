package com.sep.sep_backend.progress;

import com.sep.sep_backend.userVocabulary.UserVocabularyService;
import com.sep.sep_backend.vocabulary.Vocabulary;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * REST-Controller für die Bereitstellung von fortschrittsbezogenen Endpunkten.
 * Bietet API-Zugriff zum Abrufen von Benutzerfortschrittsdaten.
 */
@RestController
@RequestMapping("/api/progress")
@CrossOrigin
public class ProgressController {

    private final ProgressService progressService;

    private final UserVocabularyService userVocabularyService;

    public ProgressController(ProgressService progressService, UserVocabularyService userVocabularyService) {
        this.progressService = progressService;
        this.userVocabularyService = userVocabularyService;
    }

    @GetMapping("/{userId}")
    public ProgressDto getProgress(@PathVariable Long userId) {
        return progressService.getProgressForUser(userId);
    }

    @PostMapping("/{userId}/word-learned")
    public void wordLearned(@PathVariable Long userId) {
        progressService.incrementWordsLearned(userId);
    }

    @GetMapping("/wordsLearned")
    public long numberOfLearnedWords(@RequestParam Long userId) {
        return progressService.learnedWordsDisplay(userId);
    }

    @GetMapping("/learnedVocabularies")
    public List<Vocabulary> getLearnedWords(@RequestParam Long userId,
            @RequestParam(required = false) String language) {
        return userVocabularyService.getLearnedVocabularies(userId, language);
    }
}
