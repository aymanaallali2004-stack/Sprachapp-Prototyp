import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { ProgressDto } from './progress.dto';
import {VocabularyDTO} from '../interfaces/VocabularyDTO';


/**
 * Service zur Verwaltung von Benutzerfortschrittsdaten.
 */
@Injectable({ providedIn: 'root' })
export class ProgressService {
  private baseUrl = 'http://localhost:8080/api/progress';

  constructor(private http: HttpClient) {}

  getProgress(userId: number): Observable<ProgressDto> {
    return this.http.get<ProgressDto>(`${this.baseUrl}/${userId}`);
  }

  numberOfWordsLearned(userId: number): Observable<number> {
    return this.http.get<number>(this.baseUrl + "/wordsLearned", {
      params: { userId: userId.toString() }
    });
  }

  getLearnedWords(userId: number): Observable<VocabularyDTO []> {
    return this.http.get<VocabularyDTO []>(this.baseUrl + "/learnedVocabularies")
  }
}
