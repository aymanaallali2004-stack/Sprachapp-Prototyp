package com.sep.sep_backend.levelsystem;

import org.springframework.stereotype.Service;

@Service
public class LevelSystemService {

    public LevelProgress addXp(int level, int currentXp, int xpToAdd) {
        if (xpToAdd <= 0) {
            return new LevelProgress(level, currentXp, LevelConfig.xpNeededForNextLevel(level), 0);
        }

        int newLevel = level;
        int newXp = currentXp + xpToAdd;
        int levelsGained = 0;

        while (newLevel < LevelConfig.MAX_LEVEL) {
            int needed = LevelConfig.xpNeededForNextLevel(newLevel);
            if (newXp < needed) break;

            newXp -= needed;
            newLevel++;
            levelsGained++;
        }

        return new LevelProgress(
                newLevel,
                newXp,
                LevelConfig.xpNeededForNextLevel(newLevel),
                levelsGained
        );
    }
}
