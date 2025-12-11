package com.sep.sep_backend.progress;

import org.springframework.web.bind.annotation.*;

/**
 * REST controller for exposure of progress-related endpoints.
 * Provides API access to fetch user progress data.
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
}
