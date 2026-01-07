package com.sep.sep_backend.progress;

import org.springframework.web.bind.annotation.*;

/**
 * REST-Controller für die Bereitstellung von fortschrittsbezogenen Endpunkten.
 * Bietet API-Zugriff zum Abrufen von Benutzerfortschrittsdaten.
 */
@RestController
@RequestMapping("/api/progress")
@CrossOrigin
public class ProgressController {

    private final ProgressService progressService;

    public ProgressController(ProgressService progressService) {
        this.progressService = progressService;
    }

    @GetMapping("/{userId}")
    public ProgressDto getProgress(@PathVariable Long userId) {
        return progressService.getProgressForUser(userId);
    }

    @PostMapping("/{userId}/word-learned")
    public void wordLearned(@PathVariable Long userId) {
        progressService.incrementWordsLearned(userId);
    }
}
