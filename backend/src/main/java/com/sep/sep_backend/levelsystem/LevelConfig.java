package com.sep.sep_backend.levelsystem;

public final class LevelConfig {
    private LevelConfig() {}

    public static final int START_LEVEL = 1;
    public static final int BASE_XP = 10;          // XP gebracht für zweite Level
    public static final int XP_PER_LEVEL = 10;      // wie viel mehr verlangt naechste level
    public static final int MAX_LEVEL = 100;

    public static int xpNeededForNextLevel(int level) {

        return BASE_XP + (level - 1) * XP_PER_LEVEL;
    }
}