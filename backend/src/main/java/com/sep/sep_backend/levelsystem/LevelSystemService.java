package com.sep.sep_backend.levelsystem;

import org.springframework.stereotype.Service;

@Service
public class LevelSystemService {


    public LevelProgress addXp(int level, int currentXp, int xpToAdd) {
       // validiert level, ob existiert
        LevelConfig.validateLevel(level);

        if (currentXp < 0) {
            throw new IllegalArgumentException("currentXp must be >= 0 but was " + currentXp);
        }
        if (xpToAdd < 0) {
            throw new IllegalArgumentException("xpToAdd must be >= 0 but was " + xpToAdd);
        }

        // was passiert, wenn man maxlevel erreicht, wird zuruckgesetzt
        if (LevelConfig.isMaxLevel(level)) {
            return new LevelProgress(LevelConfig.MAX_LEVEL, 0, 0, 0);
        }

        int newLevel = level;
        long newXp = (long) currentXp + (long) xpToAdd;
        int levelsGained = 0;


        while (newLevel < LevelConfig.MAX_LEVEL) {
            int needed = LevelConfig.xpNeededForNextLevel(newLevel);

            if (newXp < needed) break;

            newXp -= needed;
            newLevel++;
            levelsGained++;

            // wenn max erreicht, dann reset xp
            if (newLevel >= LevelConfig.MAX_LEVEL) {
                newLevel = LevelConfig.MAX_LEVEL;
                newXp = 0;
                break;
            }
        }

        int xpNeededNext = LevelConfig.xpNeededForNextLevel(newLevel);
        int newCurrentXp;

        if (newLevel >= LevelConfig.MAX_LEVEL) {
            newCurrentXp = 0;
            xpNeededNext = 0;
        } else {

            long capped = Math.min(newXp, Integer.MAX_VALUE);
            newCurrentXp = (int) capped;

            if (xpNeededNext > 0 && newCurrentXp >= xpNeededNext) {
                newCurrentXp = xpNeededNext - 1;
            }
        }

        return new LevelProgress(newLevel, newCurrentXp, xpNeededNext, levelsGained);
    }
}
