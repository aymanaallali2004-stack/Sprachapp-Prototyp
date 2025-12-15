package com.sep.sep_backend.user;

import com.sep.sep_backend.userVocabulary.UserVocabulary;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.sep.sep_backend.visitedCourse.VisitedCourse;
import jakarta.persistence.*;
import java.util.List;


@Entity
@Table(name = "users") // weil "user" in paar DB schon reserviertes Wort ist
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    private String firstName;

    private String lastName;

    // Passwort-Hash (später mit BCrypt), aktuell noch Klartext
    @JsonIgnore // damit der Hash nicht im Json file vorkommt
    @Column(nullable = false)
    private String passwordHash;

    // damit username unique ist!
    @Column(unique = true, nullable = false)
    private String username;

    public User() {}

    public User(String firstName, String lastName, String passwordHash, String username) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.passwordHash = passwordHash;
        this.username = username;

    }

    @OneToMany(mappedBy = "user")
    private List<UserVocabulary> userVocabularyList;

    @OneToMany(mappedBy = "user")
    private List<VisitedCourse>  visitedCourseList;

     // ---------- Getter und Setter ------------------

    // kein setter für Id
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

    // getter & setter für lastName

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    // getter & setter für passwordHash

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

}
