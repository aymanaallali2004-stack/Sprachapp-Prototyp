import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { ProgressDto } from './progress.dto';
import {VocabularyDTO} from '../interfaces/VocabularyDTO';
import {HttpHeaders} from '@angular/common/http';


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
    const token = localStorage.getItem('token');
    const headers = new HttpHeaders({'X-Auth-Token': token || ''});

    return this.http.get<VocabularyDTO []>(`${this.baseUrl}/learnedVocabularies?userId=${userId}`,
      {headers});
  }
}
