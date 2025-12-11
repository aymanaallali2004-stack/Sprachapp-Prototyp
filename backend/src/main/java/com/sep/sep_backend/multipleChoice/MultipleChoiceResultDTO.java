package com.sep.sep_backend.multipleChoice;

import lombok.*;
@Getter
@Setter
public class MultipleChoiceResultDTO {
    private boolean correct;

    private String message;

    public MultipleChoiceResultDTO(boolean correct, String message) {
        this.correct=correct;
        this.message=message;
    }
}
