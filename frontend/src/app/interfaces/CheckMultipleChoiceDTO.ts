import {VocabularyDTO} from './VocabularyDTO';

export interface CheckMultipleChoiceDTO{
  correctAnswer: string;
  index: number;
  clicked: string[][];
  options: String [];
}
