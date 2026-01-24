package com.sep.sep_backend.dialog;

import java.util.List;

/**
 * DTO für eine vollständige Dialog-Lektion.
 * Enthält Metadaten (Titel/Szenario) sowie Teilnehmer und Dialogschritte.
 */
public class DialogLessonDto {

    private String id;
    private int levelNumber;
    private String title;
    private String scenario;
    private List<DialogParticipantDto> participants;
    private List<DialogStepDto> steps;

    public DialogLessonDto() {
    }

    /**
     * Erstellt ein DialogLessonDto mit allen Werten.
     *
     * @param id           Lektion-ID
     * @param levelNumber  Level-Nummer
     * @param title        Titel
     * @param scenario     Szenario/Beschreibung
     * @param participants Teilnehmer (DTOs)
     * @param steps        Dialogschritte (DTOs)
     */
    public DialogLessonDto(String id, int levelNumber, String title, String scenario,
                           List<DialogParticipantDto> participants, List<DialogStepDto> steps) {
        this.id = id;
        this.levelNumber = levelNumber;
        this.title = title;
        this.scenario = scenario;
        this.participants = participants;
        this.steps = steps;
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

    public List<DialogParticipantDto> getParticipants() {
        return participants;
    }

    public List<DialogStepDto> getSteps() {
        return steps;
    }
}
