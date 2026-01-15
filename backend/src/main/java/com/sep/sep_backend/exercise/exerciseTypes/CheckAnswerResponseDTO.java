package com.sep.sep_backend.exercise.exerciseTypes;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CheckAnswerResponseDTO {
    private boolean check;

    public CheckAnswerResponseDTO(boolean check) {
        this.check=check;
    }
}
