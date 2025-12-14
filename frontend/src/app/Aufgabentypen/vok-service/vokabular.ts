import { Injectable } from '@angular/core';
import {CheckMultipleChoiceDTO} from '../../interfaces/CheckMultipleChoiceDTO';
import {MultipleChoiceResultDTO} from '../../interfaces/MultipleChoiceResultDTO';
import {HttpClient} from '@angular/common/http';
import {Observable} from 'rxjs';
import {VocabularyDTO} from '../../interfaces/VocabularyDTO';

@Injectable({
  providedIn: 'root'
})
export class VokabularService {


  constructor(private http: HttpClient) {
  }
  checkAnswer(request: CheckMultipleChoiceDTO): Observable<MultipleChoiceResultDTO> {
    return this.http.post<MultipleChoiceResultDTO>(
      '/api/multiple-choice/check',
      request
    );
  }

  loadVocabularies(correctAnswer: string, difficulty: string): Observable<VocabularyDTO[]> {
    return this.http.get<VocabularyDTO[]>(
      'api/multiple-choice/exercises/vocabularies',
      {
        params: {
          correctAnswer: correctAnswer,
          difficulty: difficulty
        }
      }
    );
  }

  loadRandomVocabulary(difficulty: string): Observable<VocabularyDTO> {
    return this.http.get<VocabularyDTO>('api/multiple-choice/exercises/randomVocabulary',
      {
        params: {
          difficulty: difficulty
        }
      });
  }
}
