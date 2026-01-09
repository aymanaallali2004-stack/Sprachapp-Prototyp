package com.sep.sep_backend.leaderboard;

/**
 * DTO für einen Eintrag in der Rangliste.
 */
public class LeaderboardDTO {
    private Long id;
    private String username;
    private int level;
    private int currentXp;
    private int totalXp;
    private boolean hasProfileImage;

    public LeaderboardDTO() {
    }

    public LeaderboardDTO(Long id, String username, int level, int currentXp, int totalXp, boolean hasProfileImage) {
        this.id = id;
        this.username = username;
        this.level = level;
        this.currentXp = currentXp;
        this.totalXp = totalXp;
        this.hasProfileImage = hasProfileImage;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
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

    public int getTotalXp() {
        return totalXp;
    }

    public void setTotalXp(int totalXp) {
        this.totalXp = totalXp;
    }

    public boolean getHasProfileImage() {
        return hasProfileImage;
    }

    public void setHasProfileImage(boolean hasProfileImage) {
        this.hasProfileImage = hasProfileImage;
    }
}
