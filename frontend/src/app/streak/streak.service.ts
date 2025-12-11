// src/app/streak/streak.service.ts
import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { StreakModel } from './streak.model';

/**
 * Service to handle streak operations, including fetching status and registering daily activity.
 */
@Injectable({
  providedIn: 'root'
})
export class StreakService {

  private baseUrl = 'http://localhost:8080/api/streaks';

  constructor(private http: HttpClient) {}

  getStreak(userId: number): Observable<StreakModel> {
    return this.http.get<StreakModel>(`${this.baseUrl}/${userId}`);
  }

  registerDailyActivity(userId: number): Observable<StreakModel> {
    return this.http.post<StreakModel>(`${this.baseUrl}/${userId}/daily`, {});
  }
}
