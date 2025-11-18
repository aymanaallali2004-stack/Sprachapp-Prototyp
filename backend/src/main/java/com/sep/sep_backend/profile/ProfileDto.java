package com.sep.sep_backend.profile;

public class ProfileDto {

    private String firstName;
    private String lastName;
    private String username;
    private String location;
    private String bio;
    private int level;
    private int currentXp;
    private int levelXp;
    private int learnedWords;

    public ProfileDto() {


    }

    public ProfileDto(String firstName,
                      String lastName,
                      String username,
                      String location,
                      String bio,
                      int level,
                      int currentXp,
                      int levelXp,
                      int learnedWords) {

                                        this.firstName = firstName;
                                        this.lastName = lastName;
                                        this.username = username;
                                        this.location = location;
                                        this.bio = bio;
                                        this.level = level;
                                        this.currentXp = currentXp;
                                        this.levelXp = levelXp;
                                        this.learnedWords = learnedWords;
    }



    // getter und setter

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

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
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

    public void setLevelXp(int levelXp) {this.levelXp = levelXp; }


    public int getLearnedWords() {return learnedWords;  }

    public void setLearnedWords(int learnedWords) {this.learnedWords = learnedWords; }
}
