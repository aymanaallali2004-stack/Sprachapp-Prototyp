package com.sep.sep_backend.leaderboard;

/**
 * DTO für einen Eintrag in der Rangliste.
 */
public class LeaderboardDTO {
    private Long id;
    private String username;
    private int level;
    private int currentXp;

    public LeaderboardDTO() {
    }

    public LeaderboardDTO(Long id, String username, int level, int currentXp) {
        this.id = id;
        this.username = username;
        this.level = level;
        this.currentXp = currentXp;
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
}
