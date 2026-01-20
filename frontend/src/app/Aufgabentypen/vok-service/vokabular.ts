import { Injectable } from '@angular/core';
import { CheckMultipleChoiceDTO } from '../../interfaces/CheckMultipleChoiceDTO';
import { MultipleChoiceResultDTO } from '../../interfaces/MultipleChoiceResultDTO';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { VocabularyDTO } from '../../interfaces/VocabularyDTO';

@Injectable({
  providedIn: 'root'
})
export class VokabularService {


  constructor(private http: HttpClient) {
  }

  //Nimmt eine CheckMultipleChoiceDTO entgegen, um den User-Input zu überprüfen. Sie gibt am Ende eine MultipleChoiceResultDTO zurück,
  // in der drin steht,
  // ob es richtig ist und was der User für ein String angezeigt bekommen werden soll.
  checkAnswer(request: {
    vocabularyId: number;
    options: string[];
    index: number;
    correctAnswer: string;
    userId: number | null;
    clicked: string[][]
  }): Observable<MultipleChoiceResultDTO> {
    return this.http.post<MultipleChoiceResultDTO>(
      'http://localhost:8080/api/multiple-choice/exercises/check',
      request
    );
  }

  //Nimmt ein String entgegen der eine richtige Antwort sein soll und den Schwierigkeitsgrad,
  // um in der Datenbank dann Antwortmöglichkeiten mit der richtigen Antwort zu laden.
  loadVocabularies(correctAnswer: string, difficulty: string, isPhrase: boolean, language: string = 'English'): Observable<VocabularyDTO[]> {
    return this.http.get<VocabularyDTO[]>(
      'http://localhost:8080/api/multiple-choice/exercises/vocabularies',
      {
        params: {
          correctAnswer: correctAnswer,
          difficulty: difficulty,
          isPhrase: isPhrase,
          language: language
        }
      }
    );
  }

  //Nimmt ein String entgegen, um eine Vokabel mit einem bestimmtem Schwierigkeitsgrad zu laden und gibt ein Observable
  //von VocabularyDTO zurück.
  loadRandomVocabulary(difficulty: string, isPhrase: boolean): Observable<VocabularyDTO> {
    return this.http.get<VocabularyDTO>('http://localhost:8080/api/multiple-choice/exercises/randomVocabulary',
      {
        params: {
          difficulty: difficulty,
          isPhrase: isPhrase
        }
      });
  }
}
