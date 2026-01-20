/**
 * Interner Dialog-Schritt.
 *
 * Ein Schritt ist entweder eine normale Textzeile (LINE) oder ein Auswahlpunkt (CHOICE).
 */
package com.sep.sep_backend.dialog;

import java.util.Collections;
import java.util.List;
import java.util.Optional;

public class DialogStep {

    private final String id;
    private final DialogStepType type;
    private final String speakerId;
    private final String text;
    private final List<DialogOption> options;
    private final String correctOptionId;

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

    // Factory für normale Dialogzeile
    public static DialogStep line(String id, String speakerId, String text) {
        return new DialogStep(id, DialogStepType.LINE, speakerId, text, Collections.emptyList(), null);
    }

    // Factory für Choice-Schritt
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

    // Liefert die korrekte Option (falls vorhanden)
    public Optional<DialogOption> getCorrectOption() {
        if (correctOptionId == null || correctOptionId.isBlank()) {
            return Optional.empty();
        }
        return options.stream().filter(o -> correctOptionId.equals(o.getId())).findFirst();
    }
}
