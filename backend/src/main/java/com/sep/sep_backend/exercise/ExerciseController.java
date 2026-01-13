package com.sep.sep_backend.exercise;

import com.sep.sep_backend.exercise.exerciseTypes.SingleChoiceDTO;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import java.util.List;

@Controller
@CrossOrigin("http://localhost:4200")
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
