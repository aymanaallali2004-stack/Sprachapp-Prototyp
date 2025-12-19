package com.sep.sep_backend.user;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

/**
 * Entity für einen Benutzer.
 *
 * <p>Hier liegen die Basisdaten vom Benutzer. Das Profilbild speichern wir als Byte-Array in der DB,
 * damit wir keine extra Storage-Abhängigkeit brauchen.</p>
 */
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

    private String bio;

    // Passwort-Hash (später mit BCrypt), aktuell noch Klartext
    @JsonIgnore
    private String passwordHash;

    // level system
    private int level = 1;

    private int currentXp = 0;

    private int totalXp = 0;

    private int learnedWords = 0;

    // Profilbild als Bytes (wird nur geladen, wenn wir es wirklich brauchen)
    @Lob
    @Basic(fetch = FetchType.LAZY)
    private byte[] profileImage;

    // Content-Type vom Bild (z.B. image/png)
    private String profileImageContentType;


    public User() {
    }

    // GETTER SETTER falls lombok nicht funktioniert
    public int getLevel() {
        return level;
    }

    public void setLevel(int level) {
        this.level = level;
    }

    public int getCurrentXp() {
        return currentXp;
    }

    public void setCurrentXp(int currentXp) {
        this.currentXp = currentXp;
    }

    public int getTotalXp() {
        return totalXp;
    }

    public void setTotalXp(int totalXp) {
        this.totalXp = totalXp;
    }

    public int getLearnedWords() {
        return learnedWords;
    }

    public void setLearnedWords(int learnedWords) {
        this.learnedWords = learnedWords;
    }

    public String getBio() {
        return bio;
    }

    public void setBio(String bio) {
        this.bio = bio;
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

    public byte[] getProfileImage() {
        return profileImage;
    }

    public void setProfileImage(byte[] profileImage) {
        this.profileImage = profileImage;
    }

    public String getProfileImageContentType() {
        return profileImageContentType;
    }

    public void setProfileImageContentType(String profileImageContentType) {
        this.profileImageContentType = profileImageContentType;
    }
}
