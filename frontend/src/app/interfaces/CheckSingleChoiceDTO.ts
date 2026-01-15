export interface CheckSingleChoiceDTO {
  userId: number;
  vocabularyId: number;
  exerciseId: number;
  selectedAnswer: string;
  index: number;
  clicked: string [];
}
