/**
 * DTO für Teilnehmer (Name + kleines Avatar-Symbol).
 */
package com.sep.sep_backend.dialog;

public class DialogParticipantDto {

    private String id;
    private String name;
    private String avatarEmoji;

    public DialogParticipantDto() {
    }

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
