import {VocabularyDTO} from './VocabularyDTO';

export interface CheckMultipleChoiceDTO{

  userId: number;
  vocabularyId: number;

  correctAnswer: string;
  index: number;
  clicked: string[][];
  options: String [];
}
