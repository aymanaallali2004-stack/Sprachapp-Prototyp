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


    private String firstName;

    private String lastName;

    @JsonIgnore // damit der Hash nicht im Json file vorkommt
    @Column(nullable = false)
    private String passwordHash;

    // damit username unique ist!
    @Column(unique = true, nullable = false)
    private String username;

    @Column(name = "lessons_completed", nullable = false)
    private int lessonsCompleted = 0;

    @Column(name = "overall_progress_percent", nullable = false)
    private int overallProgressPercent = 0;

    @Column(name = "words_learned", nullable = false)
    private int wordsLearned = 0;

    @Column(name = "xp", nullable = false)
    private int xp = 0;

    public User() {}

    public User(String firstName, String lastName, String passwordHash, String username) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.passwordHash = passwordHash;
        this.username = username;

    }
}
