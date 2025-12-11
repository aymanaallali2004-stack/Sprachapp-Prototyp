package com.sep.sep_backend.streak;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

/**
 * Represents a user's learning streak.
 * Tracks the current streak, longest streak, and the date of the last activity.
 */
@Entity
@Table(name = "streaks")
@Getter
@Setter
public class Streak {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @Column(nullable = false)
    private Long userId;

    @Column(nullable = false)
    private int currentStreak;

    @Column(nullable = false)
    private int longestStreak;

    @Column
    private LocalDate lastActiveDate;

    public Streak() {
    }

    public Streak(Long userId, int currentStreak, int longestStreak, LocalDate lastActiveDate) {
        this.userId = userId;
        this.currentStreak = currentStreak;
        this.longestStreak = longestStreak;
        this.lastActiveDate = lastActiveDate;
    }
}
