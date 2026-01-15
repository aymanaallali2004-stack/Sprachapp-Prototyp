import {Injectable} from '@angular/core';
import {HttpClient} from '@angular/common/http';
import {SingleChoiceAnswerDTO} from '../interfaces/SingleChoiceAnswerDTO';
import {CheckAnswerResponseDTO} from '../interfaces/CheckAnswerResponseDTO';

@Injectable({
  providedIn: 'root'
})
export class ExerciseService {

  constructor(private http: HttpClient) {

  }
  // API-Aufruf an die Controller-Klasse, die den Service aufruft.
  checkSingleChoiceAnswer(singleChoiceAnswerDTO: SingleChoiceAnswerDTO) {
   return this.http.post<CheckAnswerResponseDTO>(
      'http://localhost:8080/api/exercises/singleChoice/check',
      singleChoiceAnswerDTO);
  }

}
