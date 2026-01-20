package com.sep.sep_backend.exercise;

import com.sep.sep_backend.exercise.exerciseTypes.CheckAnswerResponseDTO;
import com.sep.sep_backend.exercise.exerciseTypes.CheckSingleChoiceDTO;
import com.sep.sep_backend.exercise.exerciseTypes.SingleChoiceDTO;
import com.sep.sep_backend.visitedCourse.VisitedCourseService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Ein Controller, der die API-Aufrufe für die Überprüfung der SingleChoice-Aufgaben übernimmt und diese auch an das Frontend lädt.
 */
@CrossOrigin(origins = "https://localhost:4200")
@RestController
@RequestMapping("/api/exercises")
public class ExerciseController {

    private final ExerciseService exerciseService;

    private final VisitedCourseService visitedCourseService;

    public ExerciseController(ExerciseService exerciseService, VisitedCourseService visitedCourseService) {
        this.exerciseService = exerciseService;
        this.visitedCourseService = visitedCourseService;
    }

    /**
     * Gibt eine Liste von SingleChoice Aufgaben zurück.
     * @return List<SingleChoiceDTO>
     */
    // Ruft den Service für das Laden von SingleChoice Aufgaben auf.
    @GetMapping("/beginnerCourse")
    public List<SingleChoiceDTO> loadOnlySingleChoiceExercises() {
        return exerciseService.loadOnlySingleChoiceExercises();
    }

    /**
     * Nimmt eine DTO die Informationen über die SingleChoice Aufgabe enthält, die sie für das Überprüfen braucht.
     * @param singleChoiceAnswerDTO CheckSingleChoiceDTO
     * @return ResponseEntity<CheckAnswerResponseDTO>
     */
    // Nimmt ein RequestBody entgegen, indem Daten enthalten sind für die Überprüfung einer Antwortmöglichkeit.
    @PostMapping("/singleChoice/check")
    public ResponseEntity<CheckAnswerResponseDTO> checkSingleChoice(@RequestBody CheckSingleChoiceDTO singleChoiceAnswerDTO) {
        if(singleChoiceAnswerDTO.getSelectedAnswer().isEmpty()) {
            return ResponseEntity.status(HttpStatus.UNPROCESSABLE_ENTITY).build();
        }
        boolean check = this.exerciseService.checkSingleChoiceAnswer(singleChoiceAnswerDTO);
        return ResponseEntity.ok(new CheckAnswerResponseDTO(check));
    }

    /**
     * Dieser Aufruf setzt einen Kurs auf completed.
     * @param userID Long
     * @param courseID Long
     * @param request request
     * @return ResponseEntity<Void>
     */
    @PatchMapping("/{userID}/{courseID}/completed")
    public ResponseEntity<Void> setCompleted(
            @PathVariable Long userID,
            @PathVariable Long courseID,
            @RequestBody CompletedRequest request
    ) {
        visitedCourseService.setCompleted(userID, courseID, request.completed());
        return ResponseEntity.noContent().build();
    }

    /**
     *
     * @param completed
     */
    public record CompletedRequest(boolean completed) {}
}
