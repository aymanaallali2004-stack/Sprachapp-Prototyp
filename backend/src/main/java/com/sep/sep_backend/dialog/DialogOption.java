/**
 * Interne Antwortoption für einen Choice-Schritt.
 */
package com.sep.sep_backend.dialog;

public class DialogOption {

    private final String id;
    private final String text;

    public DialogOption(String id, String text) {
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
