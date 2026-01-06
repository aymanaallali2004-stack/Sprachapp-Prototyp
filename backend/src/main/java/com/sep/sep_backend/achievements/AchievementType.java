package com.sep.sep_backend.achievements;

import lombok.Getter;

@Getter
public enum AchievementType {
    VOCAB_10("Vokabel-Meister", "10 Vokabeln korrekt gelernt", "school", 50),
    STREAK_7("Dranbleiber", "7-Tage-Streak erreicht", "local_fire_department", 100),
    COURSE_COMPLETED("Kurs-Champion", "Einen Kurs erfolgreich abgeschlossen", "emoji_events", 200);

    private final String name;
    private final String description;
    private final String iconName; // Google Material Icon Name
    private final int xpReward;

    AchievementType(String name, String description, String iconName, int xpReward) {
        this.name = name;
        this.description = description;
        this.iconName = iconName;
        this.xpReward = xpReward;
    }
}
