/**
 * Interne Modellklasse für eine Dialog-Lektion.
 *
 * Diese Klasse wird bewusst nicht direkt an das Frontend zurückgegeben,
 * weil sie auch die korrekten Lösungen enthalten kann.
 */
package com.sep.sep_backend.dialog;

import java.util.List;
import java.util.Optional;

public class DialogLesson {

    private final String id;
    private final int levelNumber;
    private final String title;
    private final String scenario;
    private final List<DialogParticipant> participants;
    private final List<DialogStep> steps;

    /**
     * Erstellt eine neue Dialog-Lektion.
     *
     * @param id           eindeutige ID
     * @param levelNumber  Level-Nummer
     * @param title        Titel
     * @param scenario     Szenario/Beschreibung
     * @param participants Teilnehmer
     * @param steps        Dialogschritte
     */
    public DialogLesson(
            String id,
            int levelNumber,
            String title,
            String scenario,
            List<DialogParticipant> participants,
            List<DialogStep> steps
    ) {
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

    public List<DialogParticipant> getParticipants() {
        return participants;
    }

    public List<DialogStep> getSteps() {
        return steps;
    }

    /**
     * Sucht einen Schritt in der Lektion anhand der Schritt-ID.
     *
     * @param stepId ID des gesuchten Schritts
     * @return Optional mit DialogStep, falls gefunden
     */
    public Optional<DialogStep> findStep(String stepId) {
        if (stepId == null) {
            return Optional.empty();
        }
        return steps.stream().filter(s -> stepId.equals(s.getId())).findFirst();
    }
}
