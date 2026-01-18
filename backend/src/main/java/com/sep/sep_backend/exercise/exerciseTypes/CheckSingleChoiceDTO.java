package com.sep.sep_backend.exercise.exerciseTypes;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class CheckSingleChoiceDTO {

    private Long userId;

    private Long vocabularyId;

    private Long exerciseId;

    private String selectedAnswer;

    private int index;

    private List<String> clicked;
}
