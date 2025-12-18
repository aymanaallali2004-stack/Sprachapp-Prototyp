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

    @Column(unique = true, nullable = false)
    private String username;

    // Passwort-Hash (später mit BCrypt), aktuell noch Klartext
    @JsonIgnore
    private String passwordHash;

    // level system
    private int level = 1;

    private int currentXp = 0;

    private int totalXp = 0;

    private int learnedWords = 0;

    public User() {
    }
}
