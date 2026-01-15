package com.sep.sep_backend.exercise;

import com.sep.sep_backend.exercise.exerciseTypes.CheckAnswerResponseDTO;
import com.sep.sep_backend.exercise.exerciseTypes.CheckSingleChoiceDTO;
import com.sep.sep_backend.exercise.exerciseTypes.SingleChoiceDTO;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/exercises")
public class ExerciseController {

    private final ExerciseService exerciseService;

    public ExerciseController(ExerciseService exerciseService) {
        this.exerciseService = exerciseService;
    }

    // Ruft den Service für das Laden von SingleChoice Aufgaben auf.
    @GetMapping("/beginnerCourse")
    public List<SingleChoiceDTO> loadOnlySingleChoiceExercises() {
        return exerciseService.loadOnlySingleChoiceExercises();
    }

    // Nimmt ein RequestBody entgegen, indem Daten enthalten sind für die Überprüfung einer Antwortmöglichkeit.
    @PostMapping("/singleChoice/check")
    public ResponseEntity<CheckAnswerResponseDTO> checkSingleChoice(@RequestBody CheckSingleChoiceDTO singleChoiceAnswerDTO) {
        if(singleChoiceAnswerDTO.getSelectedAnswer().isEmpty()) {
            return ResponseEntity.status(HttpStatus.UNPROCESSABLE_ENTITY).build();
        }
        boolean check = this.exerciseService.checkSingleChoiceAnswer(singleChoiceAnswerDTO);
        return ResponseEntity.ok(new CheckAnswerResponseDTO(check));
    }
}
