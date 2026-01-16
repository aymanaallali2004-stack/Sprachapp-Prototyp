package com.sep.sep_backend.multipleChoice;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;

@Getter
@Setter
public class CheckMultipleChoiceDTO {

    private Long userId;

    private Long vocabularyId;

    private String correctAnswer;

    private int index;

    private List<List<String>> clicked;

    private List<String> options;

    private String language;
}
