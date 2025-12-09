package com.sep.sep_backend.user;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;


@Entity
@Table(name = "users") // weil "user" in paar DB schon reserviertes Wort ist
@Getter
@Setter
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

//    @Column(nullable = false)
    private Long StreakId;

    private String firstName;

    private String lastName;

    @JsonIgnore // damit der Hash nicht im Json file vorkommt
    @Column(nullable = false)
    private String passwordHash;

    // damit username unique ist!
    @Column(unique = true, nullable = false)
    private String username;

    // Neue Felder für Dashboard
    @Column(nullable = false)
    private int lessonsCompleted = 0;

    @Column(nullable = false)
    private int wordsLearned = 0;

    @Column(nullable = false)
    private int xp = 0;   // XP als Belohnung für Streaks

    /**
     * 0–100, Prozent der Ziele / Kurse / whatever.
     * Später kann man das auch dynamisch berechnen,
     * vorerst speichern wir es einfach.
     */
    @Column(nullable = false)
    private int overallProgressPercent = 0;

    public User() {}

    public User(String firstName, String lastName, String passwordHash, String username) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.passwordHash = passwordHash;
        this.username = username;

    }
}
