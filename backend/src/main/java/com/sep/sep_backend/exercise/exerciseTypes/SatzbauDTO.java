package com.sep.sep_backend.exercise.exerciseTypes;

import com.sep.sep_backend.exercise.ExerciseContentDTO;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class SatzbauDTO extends ExerciseContentDTO {

    private String question;

    private String answer;

    private String falseAnswer;
    @Override
    public String getType() {
        return "Satzbau";
    }
}
