package com.sep.sep_backend.dialog;

import java.util.Collections;
import java.util.List;
/**
 * DTO für einen Dialog-Schritt.
 *
 * <p>Ein Schritt ist entweder eine Textzeile (LINE) oder eine Auswahl (CHOICE).
 * Bei CHOICE werden nur die Optionen mitgeliefert (keine korrekte Lösung).</p>
 */
public class DialogStepDto {

    private String id;
    private DialogStepType type;
    private String speakerId;
    private String text;
    private List<DialogOptionDto> options;

    public DialogStepDto() {
    }

    /**
     * Privater Konstruktor, damit nur die Factory-Methoden verwendet werden.
     *
     * @param id        Schritt-ID
     * @param type      Schritt-Typ
     * @param speakerId Sprecher-ID
     * @param text      Text (bei LINE)
     * @param options   Optionen (bei CHOICE)
     */
    private DialogStepDto(String id, DialogStepType type, String speakerId, String text, List<DialogOptionDto> options) {
        this.id = id;
        this.type = type;
        this.speakerId = speakerId;
        this.text = text;
        this.options = options;
    }

    /**
     * Factory-Methode für eine normale Textzeile.
     *
     * @param id        Schritt-ID
     * @param speakerId Sprecher-ID
     * @param text      Text der Zeile
     * @return DialogStepDto vom Typ LINE
     */
    public static DialogStepDto line(String id, String speakerId, String text) {
        return new DialogStepDto(id, DialogStepType.LINE, speakerId, text, Collections.emptyList());
    }

    /**
     * Factory-Methode für einen Auswahl-Schritt.
     *
     * @param id        Schritt-ID
     * @param speakerId Sprecher-ID
     * @param options   Antwortoptionen
     * @return DialogStepDto vom Typ CHOICE
     */
    public static DialogStepDto choice(String id, String speakerId, List<DialogOptionDto> options) {
        return new DialogStepDto(id, DialogStepType.CHOICE, speakerId, null, options);
    }

    public String getId() {
        return id;
    }

    public DialogStepType getType() {
        return type;
    }

    public String getSpeakerId() {
        return speakerId;
    }

    public String getText() {
        return text;
    }

    public List<DialogOptionDto> getOptions() {
        return options;
    }
}
