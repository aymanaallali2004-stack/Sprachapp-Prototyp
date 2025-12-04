package com.sep.sep_backend.streak;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Lombok;
import lombok.Setter;

import java.time.LocalDate;

@Entity
@Table(name = "streaks")
@Getter
@Setter
public class Streak {

    @Id
    private Long id;

    @Column(nullable = false)
    private Long userId;

    @Column(nullable = false)
    private int currentStreak;

    @Column(nullable = false)
    private int longestStreak;

    @Column
    private LocalDate lastActiveDate;

    public Streak() {}

    public Streak(Long userId, int currentStreak, int longestStreak, LocalDate lastActiveDate) {
        this.userId = userId;
        this.currentStreak = currentStreak;
        this.longestStreak = longestStreak;
        this.lastActiveDate = lastActiveDate;
    }


}
