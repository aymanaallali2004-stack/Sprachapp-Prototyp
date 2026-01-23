
package com.sep.sep_backend.dialog;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

/**
 * REST-Controller für das dialogbasierte Lernen.
 *
 * <p>Stellt Endpoints bereit, um Level/Lektionen abzurufen und Antworten zu prüfen.
 * Die Daten kommen aus einem Service, damit Frontend und Backend getrennt bleiben.</p>
 */
@RestController
@RequestMapping("/api/dialog-lessons")
@CrossOrigin(origins = "http://localhost:4200")
public class DialogLessonController {

    private final DialogLessonService dialogLessonService;

    /**
     * Erstellt den Controller mit dem benötigten Service.
     *
     * @param dialogLessonService Service für Dialog-Lektionen
     */
    public DialogLessonController(DialogLessonService dialogLessonService) {
        this.dialogLessonService = dialogLessonService;
    }

    /**
     * Gibt alle verfügbaren Level zurück (z.B. für eine Auswahl im Frontend).
     *
     * @param request HTTP Request (für Auth-Prüfung)
     * @return Liste der Level-DTOs
     */
    @GetMapping("/levels")
    public List<DialogLessonLevelDto> getLevels(HttpServletRequest request) {
        requireAuth(request);
        return dialogLessonService.getLevels();
    }

    /**
     * Gibt eine Lektion inkl. Dialog-Schritten zurück (ohne richtige Lösung im Klartext).
     *
     * @param lessonId ID der Lektion
     * @param request  HTTP Request (für Auth-Prüfung)
     * @return Lektion als DTO
     */
    @GetMapping("/{lessonId}")
    public DialogLessonDto getLesson(
            @PathVariable String lessonId,
            HttpServletRequest request
    ) {
        requireAuth(request);
        return dialogLessonService.getLessonDto(lessonId);
    }

    /**
     * Prüft die ausgewählte Antwortoption eines Schritts und gibt Feedback zurück.
     *
     * @param lessonId ID der Lektion
     * @param stepId   ID des Schritts
     * @param body     Request-Body mit ausgewählter Option
     * @param request  HTTP Request (für Auth-Prüfung)
     * @return Ergebnis der Prüfung inkl. Feedback
     */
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

    /**
     * Prüft, ob der Request durch den Auth-Filter authentifiziert wurde.
     *
     * @param request HTTP Request
     * @throws ResponseStatusException 401, wenn kein User im Request gesetzt ist
     */
    private void requireAuth(HttpServletRequest request) {
        Long userId = (Long) request.getAttribute("authUserId");
        if (userId == null) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Nicht eingeloggt");
        }
    }
}
