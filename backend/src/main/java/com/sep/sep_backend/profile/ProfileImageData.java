package com.sep.sep_backend.profile;

/**
 * Kleiner Datencontainer für ein Profilbild.
 *
 * <p>Wir nutzen das im Service/Controller, damit wir Bytes + Content-Type sauber zusammen haben.</p>
 */
public class ProfileImageData {

    private final byte[] bytes;
    private final String contentType;

    public ProfileImageData(byte[] bytes, String contentType) {
        this.bytes = bytes;
        this.contentType = contentType;
    }

    public byte[] getBytes() {
        return bytes;
    }

    public String getContentType() {
        return contentType;
    }
}
