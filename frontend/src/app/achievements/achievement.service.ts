import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { Achievement } from './achievement.model';

@Injectable({
  providedIn: 'root'
})
export class AchievementService {

  private apiUrl = 'http://localhost:8080/api/achievements';

  constructor(private http: HttpClient) { }

  getAchievements(userId: number): Observable<Achievement[]> {
    return this.http.get<Achievement[]>(`${this.apiUrl}/${userId}`);
  }
}
