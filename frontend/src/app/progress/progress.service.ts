import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { ProgressDto } from './progress.dto';
import { VocabularyDTO } from '../interfaces/VocabularyDTO';
import { HttpHeaders } from '@angular/common/http';


/**
 * Service zur Verwaltung von Benutzerfortschrittsdaten.
 */
@Injectable({ providedIn: 'root' })
export class ProgressService {
  private baseUrl = 'http://localhost:8080/api/progress';

  constructor(private http: HttpClient) { }

  getProgress(userId: number): Observable<ProgressDto> {
    return this.http.get<ProgressDto>(`${this.baseUrl}/${userId}`);
  }

  //Diese Methode hier ist essenziell für das Zählen der gelernten Vokabel pro User. Sie nimmt eine number Wert entgegen,
  //um für den User dann dementsprechend seine gelernten Vokabeln zu zählen.
  numberOfWordsLearned(userId: number): Observable<number> {
    return this.http.get<number>(this.baseUrl + "/wordsLearned", {
      params: { userId: userId.toString() }
    });
  }

  //Diese Methode holt sich für einen bestimmten User die gelernten Vokabeln aus dem Backend und gibt sie in Form eines
  //Arrays wieder, dass einen VocabularyDTO Type hat.
  getLearnedWords(userId: number, language?: string): Observable<VocabularyDTO[]> {
    const token = localStorage.getItem('token');
    const headers = new HttpHeaders({ 'X-Auth-Token': token || '' });

    let url = `${this.baseUrl}/learnedVocabularies?userId=${userId}`;
    if (language) {
      url += `&language=${language}`;
    }

    return this.http.get<VocabularyDTO[]>(url, { headers });
  }
}
