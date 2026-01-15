package com.sep.sep_backend.exercise.exerciseTypes;

import com.sep.sep_backend.exercise.ExerciseContentDTO;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class SingleChoiceDTO extends ExerciseContentDTO {

    private Long exerciseId;

    private Long vocabularyId;

    private String question;

    private String answer;

    private List<String> falseAnswers;

    @Override
    public String getType() {
        return "SingleChoice";
    }
}
