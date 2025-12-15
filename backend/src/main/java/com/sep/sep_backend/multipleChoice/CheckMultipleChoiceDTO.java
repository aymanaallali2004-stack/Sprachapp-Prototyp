package com.sep.sep_backend.multipleChoice;

import java.util.List;
import lombok.*;
@Getter
@Setter
public class CheckMultipleChoiceDTO {

    private String correctAnswer;

    private int index;

    private List<List<String>> clicked;

    private List<String> result;

    private List<String> options;
}
