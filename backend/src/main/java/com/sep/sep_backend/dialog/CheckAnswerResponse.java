/**
 * Response-DTO für das Prüfen einer Antwort.
 * Enthält, ob die Antwort korrekt war, sowie die richtige Option und Feedback.
 */
package com.sep.sep_backend.dialog;

public class CheckAnswerResponse {

    private boolean correct;
    private String correctOptionId;
    private String correctOptionText;
    private String feedback;

    public CheckAnswerResponse() {
    }
    /**
     * Erstellt eine CheckAnswerResponse mit allen Werten.
     *
     * @param correct           ob die Antwort korrekt ist
     * @param correctOptionId   ID der korrekten Option
     * @param correctOptionText Text der korrekten Option
     * @param feedback          Feedback/Erklärung
     */
    public CheckAnswerResponse(boolean correct, String correctOptionId, String correctOptionText, String feedback) {
        this.correct = correct;
        this.correctOptionId = correctOptionId;
        this.correctOptionText = correctOptionText;
        this.feedback = feedback;
    }

    /**
     * Gibt zurück, ob die Antwort korrekt ist.
     *
     * @return true, wenn korrekt
     */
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
