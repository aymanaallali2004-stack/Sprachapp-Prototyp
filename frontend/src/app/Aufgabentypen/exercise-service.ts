import {Injectable} from '@angular/core';
import {HttpClient} from '@angular/common/http';
import {CheckSingleChoiceDTO} from '../interfaces/CheckSingleChoiceDTO';
import {CheckAnswerResponseDTO} from '../interfaces/CheckAnswerResponseDTO';

@Injectable({
  providedIn: 'root'
})
export class ExerciseService {

  constructor(private http: HttpClient) {

  }
  // API-Aufruf an die Controller-Klasse, die den Service aufruft.
  checkSingleChoiceAnswer(singleChoiceAnswerDTO: CheckSingleChoiceDTO) {
   return this.http.post<CheckAnswerResponseDTO>(
      'http://localhost:8080/api/exercises/singleChoice/check',
      singleChoiceAnswerDTO);
  }
}
