
package com.sep.sep_backend.dialog;

/**
 * Interne Antwortoption für einen Choice-Schritt.
 * Enthält eine ID und den angezeigten Text der Option.
 */
public class DialogOption {

    private final String id;
    private final String text;

    /**
     * Erstellt eine neue DialogOption.
     *
     * @param id   eindeutige Options-ID
     * @param text Anzeigetext der Option
     */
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
