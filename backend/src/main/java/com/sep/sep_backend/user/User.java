package com.sep.sep_backend.user;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

@Entity
@Table(name = "users") // weil "user" in paar DB schon reserviertes Wort ist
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
    @Column(nullable = false)
    private int level = 1;

    @Column(nullable = false)
    private int currentXp = 0;

    @Column(nullable = false)
    private int totalXp = 0;

    @Column(nullable = false)
    private int learnedWords = 0;



    public User() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getPasswordHash() {
        return passwordHash;
    }

    public void setPasswordHash(String passwordHash) {
        this.passwordHash = passwordHash;
    }

    // getter & setter für username

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    //  getters und setters for level system
    public int getLevel() { return level; }
    public void setLevel(int level) { this.level = level; }

    public int getCurrentXp() { return currentXp; }
    public void setCurrentXp(int currentXp) { this.currentXp = currentXp; }

    public int getTotalXp() { return totalXp; }
    public void setTotalXp(int totalXp) { this.totalXp = totalXp; }

    public int getLearnedWords() { return learnedWords; }
    public void setLearnedWords(int learnedWords) { this.learnedWords = learnedWords; }
}
