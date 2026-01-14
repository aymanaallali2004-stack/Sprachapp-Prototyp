package com.sep.sep_backend.exercise.exerciseTypes;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class SingleChoiceAnswerDTO {

    private Long userId;

    private Long vocabularyId;

    private Long exerciseId;

    private String selectedAnswer;

}
