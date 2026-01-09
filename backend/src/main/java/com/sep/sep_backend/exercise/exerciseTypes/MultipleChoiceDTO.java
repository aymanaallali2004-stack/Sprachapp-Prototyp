package com.sep.sep_backend.exercise.exerciseTypes;

import com.sep.sep_backend.exercise.ExerciseContentDTO;

public class MultipleChoiceDTO extends ExerciseContentDTO {
    @Override
    public String getType() {
        return "MultipleChoice";
    }
}
