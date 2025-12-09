package com.sep.sep_backend.progress;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ProgressDto {

    private int overallPercentage;
    private int lessonsCompleted;
    private int wordsLearned;
    private int currentStreak;
    private int longestStreak;
    private int xp;   // Belohnung

    public ProgressDto(int overallPercentage,
                       int lessonsCompleted,
                       int wordsLearned,
                       int currentStreak,
                       int longestStreak,
                       int xp) {
        this.overallPercentage = overallPercentage;
        this.lessonsCompleted = lessonsCompleted;
        this.wordsLearned = wordsLearned;
        this.currentStreak = currentStreak;
        this.longestStreak = longestStreak;
        this.xp = xp;
    }
}
