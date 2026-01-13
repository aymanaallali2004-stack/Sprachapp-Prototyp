import { Component, OnInit, inject } from '@angular/core';
import { CommonModule } from '@angular/common';
import { LeaderboardService } from './leaderboard.service';
import { LeaderboardEntryDto } from './leaderboard-entry.dto';

@Component({
    selector: 'app-leaderboard',
    standalone: true,
    imports: [CommonModule],
    templateUrl: './leaderboard.html',
    styleUrl: './leaderboard.css'
})
export class Leaderboard implements OnInit {
    private leaderboardService = inject(LeaderboardService);

    leaderboard: LeaderboardEntryDto[] = [];
    isLoading = true;
    errorMessage?: string;

    ngOnInit(): void {
        this.loadLeaderboard();
    }

    loadLeaderboard(): void {
        this.isLoading = true;
        this.errorMessage = undefined;

        this.leaderboardService.getLeaderboard().subscribe({
            next: (data: LeaderboardEntryDto[]) => {
                this.leaderboard = data;
                this.isLoading = false;
            },
            error: (err: any) => {
                console.error('Error loading leaderboard:', err);
                this.errorMessage = 'Rangliste konnte nicht geladen werden.';
                this.isLoading = false;
            }
        });
    }

    /**
     * Berechnet die Medaillen-Farbe basierend auf dem Rang.
     */
    getRankClass(index: number): string {
        switch (index) {
            case 0:
                return 'rank-gold';
            case 1:
                return 'rank-silver';
            case 2:
                return 'rank-bronze';
            default:
                return '';
        }
    }

    /**
     * Gibt das passende Icon für die Top 3 zurück.
     */
    getRankIcon(index: number): string {
        switch (index) {
            case 0:
                return '🥇';
            case 1:
                return '🥈';
            case 2:
                return '🥉';
            default:
                return '';
        }
    }
}
