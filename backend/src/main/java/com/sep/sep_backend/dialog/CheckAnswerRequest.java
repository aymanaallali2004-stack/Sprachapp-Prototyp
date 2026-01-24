/**
 * Request-DTO für das Prüfen einer Antwort.
 * Enthält die vom Nutzer ausgewählte Antwortoption.
 */
package com.sep.sep_backend.dialog;

public class CheckAnswerRequest {

    private String selectedOptionId;

    public CheckAnswerRequest() {
    }

    public String getSelectedOptionId() {
        return selectedOptionId;
    }

    public void setSelectedOptionId(String selectedOptionId) {
        this.selectedOptionId = selectedOptionId;
    }
}
