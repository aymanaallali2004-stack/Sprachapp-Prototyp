package com.sep.sep_backend.achievements;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

/**
 * Repräsentiert ein freigeschaltetes Achievement (Erfolg) für einen bestimmten
 * Benutzer.
 * Speichert, wann ein Achievement freigeschaltet wurde und um welchen Typ es
 * sich handelt.
 */
@Entity
@Table(name = "achievements")
@Getter
@Setter
@NoArgsConstructor
public class Achievement {

    /**
     * Eindeutige ID für den Achievement-Eintrag.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    /**
     * Die ID des Benutzers, der dieses Achievement freigeschaltet hat.
     */
    @Column(nullable = false)
    private Long userId;

    /**
     * Der Typ des Achievements (z.B. STREAK_7, VOCAB_10).
     */
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private AchievementType achievementType;

    /**
     * Der Zeitstempel, wann das Achievement freigeschaltet wurde.
     */
    @Column(nullable = false)
    private LocalDateTime unlockedAt;

    /**
     * Erstellt ein neues Achievement für einen Benutzer.
     * Setzt den unlockedAt-Zeitstempel automatisch auf die aktuelle Zeit.
     *
     * @param userId          Die ID des Benutzers.
     * @param achievementType Der Typ des freigeschalteten Achievements.
     */
    public Achievement(Long userId, AchievementType achievementType) {
        this.userId = userId;
        this.achievementType = achievementType;
        this.unlockedAt = LocalDateTime.now();
    }
}
