package com.sep.sep_backend.profile;

import com.sep.sep_backend.user.User;
import com.sep.sep_backend.user.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.Locale;
import java.util.Optional;
import java.util.Set;

import org.springframework.transaction.annotation.Transactional;

/**
 * Service für Profilbild-Operationen (Upload, Laden, Löschen).
 *
 * <p>
 * Wichtig: wir validieren Dateityp und Größe, damit das Backend immer sauber
 * bleibt.
 * Das Frontend macht zusätzlich eine UI-Validierung, aber darauf verlassen wir
 * uns nicht.
 * </p>
 */
@Service
@Transactional
public class ProfileImageService {

    // 5 MB Limit (Akzeptanzkriterium)
    public static final long MAX_FILE_SIZE_BYTES = 5L * 1024L * 1024L;

    private static final Set<String> ALLOWED_CONTENT_TYPES = Set.of(
            "image/jpeg",
            "image/jpg",
            "image/png",
            "image/gif");

    private static final Set<String> ALLOWED_EXTENSIONS = Set.of("jpg", "jpeg", "png", "gif");

    private final UserRepository userRepository;

    public ProfileImageService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public void saveProfileImage(Long userId, MultipartFile file) {
        if (file == null || file.isEmpty()) {
            throw new IllegalArgumentException("Bitte eine Bilddatei auswählen.");
        }

        if (file.getSize() > MAX_FILE_SIZE_BYTES) {
            throw new IllegalArgumentException("Die Datei ist zu groß. Maximal 5 MB.");
        }

        String contentType = (file.getContentType() == null) ? "" : file.getContentType().toLowerCase(Locale.ROOT);
        if (!ALLOWED_CONTENT_TYPES.contains(contentType)) {
            throw new IllegalArgumentException("Nur .jpg, .jpeg, .png oder .gif sind erlaubt.");
        }

        String originalFilename = (file.getOriginalFilename() == null) ? "" : file.getOriginalFilename();
        String ext = getExtensionLowercase(originalFilename);
        if (!ALLOWED_EXTENSIONS.contains(ext)) {
            throw new IllegalArgumentException("Nur .jpg, .jpeg, .png oder .gif sind erlaubt.");
        }

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new IllegalArgumentException("User nicht gefunden"));

        try {
            // hier speichern wir das Bild direkt am User
            user.setProfileImage(file.getBytes());
            user.setProfileImageContentType(contentType);
        } catch (IOException e) {
            throw new IllegalArgumentException("Bild konnte nicht gelesen werden.");
        }

        userRepository.save(user);
    }

    public Optional<ProfileImageData> loadProfileImage(Long userId) {
        return userRepository.findById(userId)
                .map(user -> {
                    byte[] bytes = user.getProfileImage();
                    if (bytes == null || bytes.length == 0) {
                        return null;
                    }
                    String contentType = user.getProfileImageContentType();
                    if (contentType == null || contentType.isBlank()) {
                        // kleine Fallback-Logik, falls ältere DB-Einträge ohne Content-Type existieren
                        contentType = "application/octet-stream";
                    }
                    return new ProfileImageData(bytes, contentType);
                });
    }

    public void deleteProfileImage(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new IllegalArgumentException("User nicht gefunden"));

        user.setProfileImage(null);
        user.setProfileImageContentType(null);
        userRepository.save(user);
    }

    private String getExtensionLowercase(String filename) {
        int idx = filename.lastIndexOf('.');
        if (idx < 0 || idx == filename.length() - 1) {
            return "";
        }
        return filename.substring(idx + 1).toLowerCase(Locale.ROOT);
    }
}
