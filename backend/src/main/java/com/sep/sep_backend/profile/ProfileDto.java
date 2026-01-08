package com.sep.sep_backend.profile;

//data container, definiert welche Felder das Profil hat, Spring convertiert zu JSON und shhickt zu frontend
public class ProfileDto {

    private Long id;
    private String firstName;
    private String lastName;
    private String username;
    private String bio;
    private int level;
    private int currentXp;
    private int levelXp;

    private int totalXp;
    private int learnedWords;

    public ProfileDto() {
    }

    public ProfileDto(
            Long id,
            String firstName,
            String lastName,
            String username,
            String bio,
            int level,
            int currentXp,
            int levelXp,
            int totalXp,
            int learnedWords
    ) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.username = username;
        this.bio = bio;
        this.level = level;
        this.currentXp = currentXp;
        this.levelXp = levelXp;
        this.totalXp = totalXp;
        this.learnedWords = learnedWords;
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

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getBio() {
        return bio;
    }

    public void setBio(String bio) {
        this.bio = bio;
    }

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

    public int getLevelXp() {
        return levelXp;
    }

    public void setLevelXp(int levelXp) {
        this.levelXp = levelXp;
    }

    public int getTotalXp() { return totalXp; }
    public void setTotalXp(int totalXp) { this.totalXp = totalXp; }

    public int getLearnedWords() {
        return learnedWords;
    }

    public void setLearnedWords(int learnedWords) {
        this.learnedWords = learnedWords;
    }
}
