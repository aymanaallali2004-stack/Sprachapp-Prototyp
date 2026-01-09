package com.sep.sep_backend.levelsystem;

public final class LevelConfig {
    private LevelConfig() {}

    public static final int START_LEVEL = 1;
    public static final int MAX_LEVEL = 100;

    // XP fuer level 1 auf 2
    public static final int BASE_XP = 10;

    // extra XP fuer naechste Level
    public static final int XP_PER_LEVEL = 10;

    public static boolean isMaxLevel(int level) {
        return level >= MAX_LEVEL;
    }

    public static void validateLevel(int level) {
        if (level < START_LEVEL) {
            throw new IllegalArgumentException("level must be >= " + START_LEVEL + " but was " + level);
        }
        if (level > MAX_LEVEL) {
            throw new IllegalArgumentException("level must be <= " + MAX_LEVEL + " but was " + level);
        }
    }

    public static int xpNeededForNextLevel(int level) {
        validateLevel(level);

        if (level >= MAX_LEVEL) {
            return 0; // kein Level nach MAX_LEVEL
        }

        long xp = (long) BASE_XP + (long) (level - START_LEVEL) * (long) XP_PER_LEVEL;

        if (xp > Integer.MAX_VALUE) return Integer.MAX_VALUE;

        return (int) xp;
    }
}
