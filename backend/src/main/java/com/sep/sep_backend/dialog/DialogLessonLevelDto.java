package com.sep.sep_backend.dialog;

/**
 * DTO für die Level-Liste (nur Metadaten).
 * Enthält Basisinfos, ohne Dialogschritte und ohne Lösungen.
 */
public class DialogLessonLevelDto {

    private String id;
    private int levelNumber;
    private String title;
    private String scenario;

    public DialogLessonLevelDto() {
    }

    /**
     * Erstellt ein Level-DTO mit allen Werten.
     *
     * @param id          ID
     * @param levelNumber Level-Nummer
     * @param title       Titel
     * @param scenario    Szenario/Beschreibung
     */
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
