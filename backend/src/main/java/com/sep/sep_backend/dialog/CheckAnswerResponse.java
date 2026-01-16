/**
 * Response für das Prüfen einer Antwort.
 */
package com.sep.sep_backend.dialog;

public class CheckAnswerResponse {

    private boolean correct;
    private String correctOptionId;
    private String correctOptionText;
    private String feedback;

    public CheckAnswerResponse() {
    }

    public CheckAnswerResponse(boolean correct, String correctOptionId, String correctOptionText, String feedback) {
        this.correct = correct;
        this.correctOptionId = correctOptionId;
        this.correctOptionText = correctOptionText;
        this.feedback = feedback;
    }

    public boolean isCorrect() {
        return correct;
    }

    public String getCorrectOptionId() {
        return correctOptionId;
    }

    public String getCorrectOptionText() {
        return correctOptionText;
    }

    public String getFeedback() {
        return feedback;
    }
}
