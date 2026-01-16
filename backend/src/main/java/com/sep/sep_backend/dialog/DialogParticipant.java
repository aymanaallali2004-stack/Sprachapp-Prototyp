/**
 * Interner Teilnehmer eines Dialogs (z.B. Person A / Person B).
 */
package com.sep.sep_backend.dialog;

public class DialogParticipant {

    private final String id;
    private final String name;
    private final String avatarEmoji;

    public DialogParticipant(String id, String name, String avatarEmoji) {
        this.id = id;
        this.name = name;
        this.avatarEmoji = avatarEmoji;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getAvatarEmoji() {
        return avatarEmoji;
    }
}
