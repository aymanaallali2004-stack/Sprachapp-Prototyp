package com.sep.sep_backend.dialog;

import java.util.Collections;
import java.util.List;
import java.util.Optional;
/**
 * Interner Dialog-Schritt.
 *
 * <p>Ein Schritt ist entweder eine normale Textzeile (LINE) oder ein Auswahlpunkt (CHOICE).</p>
 */
public class DialogStep {

    private final String id;
    private final DialogStepType type;
    private final String speakerId;
    private final String text;
    private final List<DialogOption> options;
    private final String correctOptionId;

    /**
     * Privater Konstruktor, damit nur die Factory-Methoden verwendet werden.
     *
     * @param id              Schritt-ID
     * @param type            Schritt-Typ
     * @param speakerId       Sprecher-ID
     * @param text            Text (bei LINE)
     * @param options         Optionen (bei CHOICE)
     * @param correctOptionId ID der korrekten Option (bei CHOICE)
     */
    private DialogStep(
            String id,
            DialogStepType type,
            String speakerId,
            String text,
            List<DialogOption> options,
            String correctOptionId
    ) {
        this.id = id;
        this.type = type;
        this.speakerId = speakerId;
        this.text = text;
        this.options = options == null ? Collections.emptyList() : options;
        this.correctOptionId = correctOptionId;
    }

    /**
     * Factory-Methode für eine normale Dialogzeile.
     *
     * @param id        Schritt-ID
     * @param speakerId Sprecher-ID
     * @param text      Text der Dialogzeile
     * @return DialogStep vom Typ LINE
     */
    public static DialogStep line(String id, String speakerId, String text) {
        return new DialogStep(id, DialogStepType.LINE, speakerId, text, Collections.emptyList(), null);
    }

    /**
     * Factory-Methode für einen Auswahl-Schritt (Choice).
     *
     * @param id              Schritt-ID
     * @param speakerId       Sprecher-ID
     * @param options         Antwortoptionen
     * @param correctOptionId ID der korrekten Option
     * @return DialogStep vom Typ CHOICE
     */
    public static DialogStep choice(String id, String speakerId, List<DialogOption> options, String correctOptionId) {
        return new DialogStep(id, DialogStepType.CHOICE, speakerId, null, options, correctOptionId);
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

    public List<DialogOption> getOptions() {
        return options;
    }

    /**
     * Liefert die korrekte Option (falls vorhanden).
     *
     * @return Optional mit korrekter Option, sonst Optional.empty()
     */
    public Optional<DialogOption> getCorrectOption() {
        if (correctOptionId == null || correctOptionId.isBlank()) {
            return Optional.empty();
        }
        return options.stream().filter(o -> correctOptionId.equals(o.getId())).findFirst();
    }
}
