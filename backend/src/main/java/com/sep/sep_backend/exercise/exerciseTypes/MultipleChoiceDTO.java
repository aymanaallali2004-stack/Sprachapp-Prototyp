package com.sep.sep_backend.exercise.exerciseTypes;

import com.sep.sep_backend.exercise.ExerciseContentDTO;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class MultipleChoiceDTO extends ExerciseContentDTO {

    private String question;

    private String answer;

    private List<String> options;
    @Override
    public String getType() {
        return "MultipleChoice";
    }
}
