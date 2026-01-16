/**
 * Dieser Controller stellt Endpoints für das dialogbasierte Lernen bereit.
 *
 * Die Daten kommen aus einem Service (kein Frontend-Mock), damit Frontend und Backend sauber getrennt sind.
 */
package com.sep.sep_backend.dialog;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/api/dialog-lessons")
@CrossOrigin(origins = "http://localhost:4200")
public class DialogLessonController {

    private final DialogLessonService dialogLessonService;

    public DialogLessonController(DialogLessonService dialogLessonService) {
        this.dialogLessonService = dialogLessonService;
    }

    // Gibt alle verfügbaren Level zurück (z.B. für eine Auswahl im Frontend)
    @GetMapping("/levels")
    public List<DialogLessonLevelDto> getLevels(HttpServletRequest request) {
        requireAuth(request);
        return dialogLessonService.getLevels();
    }

    // Gibt ein Level inkl. Dialog-Schritten zurück (ohne richtige Lösung im Klartext)
    @GetMapping("/{lessonId}")
    public DialogLessonDto getLesson(
            @PathVariable String lessonId,
            HttpServletRequest request
    ) {
        requireAuth(request);
        return dialogLessonService.getLessonDto(lessonId);
    }

    // Prüft eine Antwort und gibt Feedback zurück
    @PostMapping("/{lessonId}/steps/{stepId}/check")
    public CheckAnswerResponse checkAnswer(
            @PathVariable String lessonId,
            @PathVariable String stepId,
            @RequestBody CheckAnswerRequest body,
            HttpServletRequest request
    ) {
        requireAuth(request);
        if (body == null || body.getSelectedOptionId() == null || body.getSelectedOptionId().isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "selectedOptionId required");
        }
        return dialogLessonService.checkAnswer(lessonId, stepId, body.getSelectedOptionId());
    }

    // Einfache Prüfung, ob der Request vom Auth-Filter einen User bekommen hat
    private void requireAuth(HttpServletRequest request) {
        Long userId = (Long) request.getAttribute("authUserId");
        if (userId == null) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Nicht eingeloggt");
        }
    }
}
