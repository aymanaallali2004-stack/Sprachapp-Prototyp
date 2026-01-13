package com.sep.sep_backend.exercise;

import com.sep.sep_backend.exercise.exerciseTypes.SingleChoiceDTO;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/exercises")
public class ExerciseController {

    private final ExerciseService exerciseService;

    public ExerciseController(ExerciseService exerciseService) {
        this.exerciseService = exerciseService;
    }

    @GetMapping("/beginnerCourse")
    public List<SingleChoiceDTO> loadOnlySingleChoiceExercises() {
        return exerciseService.loadOnlySingleChoiceExercises();
    }
}
