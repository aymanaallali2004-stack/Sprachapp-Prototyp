package com.sep.sep_backend.exercise.exerciseTypes;

import com.sep.sep_backend.exercise.ExerciseContentDTO;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class FreitextDTO extends ExerciseContentDTO {

    private Long exerciseId;

    private Long vocabularyId;

    private String question;

    private String answer;

    private String hint;

    @Override
    public String getType() {
        return "Freitext";
    }
}
