package com.sep.sep_backend.dialog;

/**
 * DTO für Teilnehmer eines Dialogs (Name + Avatar-Emoji).
 * Wird an das Frontend übertragen.
 */
public class DialogParticipantDto {

    private String id;
    private String name;
    private String avatarEmoji;

    public DialogParticipantDto() {
    }

    /**
     * Erstellt ein DialogParticipantDto.
     *
     * @param id          Teilnehmer-ID
     * @param name        Name
     * @param avatarEmoji Avatar-Emoji
     */
    public DialogParticipantDto(String id, String name, String avatarEmoji) {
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
