package com.sep.sep_backend.dialog;

/**
 * Interner Teilnehmer eines Dialogs (z.B. Person A / Person B).
 * Enthält ID, Namen und ein Avatar-Emoji.
 */
public class DialogParticipant {

    private final String id;
    private final String name;
    private final String avatarEmoji;

    /**
     * Erstellt einen neuen Dialog-Teilnehmer.
     *
     * @param id          Teilnehmer-ID (z.B. "A")
     * @param name        Name des Teilnehmers
     * @param avatarEmoji Avatar-Emoji
     */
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
