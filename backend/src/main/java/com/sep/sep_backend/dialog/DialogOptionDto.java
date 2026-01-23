
package com.sep.sep_backend.dialog;

/**
 * DTO für eine Antwortoption.
 * Wird an das Frontend übertragen und enthält ID sowie Text.
 */
public class DialogOptionDto {

    private String id;
    private String text;

    public DialogOptionDto() {
    }

    /**
     * Erstellt ein DialogOptionDto.
     *
     * @param id   ID der Option
     * @param text Text der Option
     */
    public DialogOptionDto(String id, String text) {
        this.id = id;
        this.text = text;
    }

    public String getId() {
        return id;
    }

    public String getText() {
        return text;
    }
}
