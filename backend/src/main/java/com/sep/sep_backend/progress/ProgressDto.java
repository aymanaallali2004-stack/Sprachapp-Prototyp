package com.sep.sep_backend.progress;

import lombok.Getter;
import lombok.Setter;

/**
 * Data Transfer Object (DTO) for transferring progress information to the
 * frontend.
 * Includes user details (name) and statistical data (percentage, lessons,
 * words, XP).
 */
@Getter
@Setter
public class ProgressDto {

    private int overallPercentage;
    private int lessonsCompleted;
    private int wordsLearned;
    private int currentStreak;
    private int longestStreak;
    private int xp; // Belohnung
    private String firstName;
    private String lastName;

    private int englishPercentage;
    private int frenchPercentage;

    public ProgressDto(int overallPercentage,
            int lessonsCompleted,
            int wordsLearned,
            int currentStreak,
            int longestStreak,
            int xp,
            String firstName,
            String lastName,
            int englishPercentage,
            int frenchPercentage) {
        this.overallPercentage = overallPercentage;
        this.lessonsCompleted = lessonsCompleted;
        this.wordsLearned = wordsLearned;
        this.currentStreak = currentStreak;
        this.longestStreak = longestStreak;
        this.xp = xp;
        this.firstName = firstName;
        this.lastName = lastName;
        this.englishPercentage = englishPercentage;
        this.frenchPercentage = frenchPercentage;
    }
}
