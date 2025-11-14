package com.sep.sep_backend.Profil;

public class ProfilDto {

    private String fullName;
    private String username;
    private String location;
    private String bio;
    private int level;
    private int currentXp;
    private int levelXp;

    public ProfilDto() {

    }

    public ProfilDto(String fullName,
                      String username,
                      String location,
                      String bio,
                      int level,
                      int currentXp,
                      int levelXp) {
        this.fullName = fullName;
        this.username = username;
        this.location = location;
        this.bio = bio;
        this.level = level;
        this.currentXp = currentXp;
        this.levelXp = levelXp;
    }


    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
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

    public void setLevelXp(int levelXp) {
        this.levelXp = levelXp;
    }
}
