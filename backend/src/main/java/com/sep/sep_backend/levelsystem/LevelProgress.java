package com.sep.sep_backend.levelsystem;

public record LevelProgress(
        int newLevel,
        int newCurrentXp,
        int xpNeededForNextLevel,
        int levelsGained
) {}