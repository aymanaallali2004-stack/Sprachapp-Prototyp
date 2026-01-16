/**
 * DTO für eine Antwortoption.
 */
package com.sep.sep_backend.dialog;

public class DialogOptionDto {

    private String id;
    private String text;

    public DialogOptionDto() {
    }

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
