/**
 * DTO für einen Dialog-Schritt.
 */
package com.sep.sep_backend.dialog;

import java.util.Collections;
import java.util.List;

public class DialogStepDto {

    private String id;
    private DialogStepType type;
    private String speakerId;
    private String text;
    private List<DialogOptionDto> options;

    public DialogStepDto() {
    }

    private DialogStepDto(String id, DialogStepType type, String speakerId, String text, List<DialogOptionDto> options) {
        this.id = id;
        this.type = type;
        this.speakerId = speakerId;
        this.text = text;
        this.options = options;
    }

    // Factory: normale Textzeile
    public static DialogStepDto line(String id, String speakerId, String text) {
        return new DialogStepDto(id, DialogStepType.LINE, speakerId, text, Collections.emptyList());
    }

    // Factory: Auswahlpunkt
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
