package com.sep.sep_backend.achievements;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name = "achievements")
@Getter
@Setter
@NoArgsConstructor
public class Achievement {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @Column(nullable = false)
    private Long userId;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private AchievementType achievementType;

    @Column(nullable = false)
    private LocalDateTime unlockedAt;

    public Achievement(Long userId, AchievementType achievementType) {
        this.userId = userId;
        this.achievementType = achievementType;
        this.unlockedAt = LocalDateTime.now();
    }
}
