/**
 * DTO für die Level-Liste (nur Metadaten).
 */
package com.sep.sep_backend.dialog;

public class DialogLessonLevelDto {

    private String id;
    private int levelNumber;
    private String title;
    private String scenario;

    public DialogLessonLevelDto() {
    }

    public DialogLessonLevelDto(String id, int levelNumber, String title, String scenario) {
        this.id = id;
        this.levelNumber = levelNumber;
        this.title = title;
        this.scenario = scenario;
    }

    public String getId() {
        return id;
    }

    public int getLevelNumber() {
        return levelNumber;
    }

    public String getTitle() {
        return title;
    }

    public String getScenario() {
        return scenario;
    }
}
