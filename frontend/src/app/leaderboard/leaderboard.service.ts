import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { LeaderboardEntryDto } from './leaderboard-entry.dto';

@Injectable({
    providedIn: 'root'
})
export class LeaderboardService {
    private apiUrl = 'http://localhost:8080/api/leaderboard';

    constructor(private http: HttpClient) { }

    /**
     * Lädt alle Nutzer für die Rangliste, sortiert nach Level und XP.
     */
    getLeaderboard(): Observable<LeaderboardEntryDto[]> {
        return this.http.get<LeaderboardEntryDto[]>(this.apiUrl);
    }
}
