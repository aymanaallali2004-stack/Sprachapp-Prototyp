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

    // Standard-Profilbild 
    private readonly defaultProfileImageUrl =
        'https://lh3.googleusercontent.com/aida-public/AB6AXuBQtLcMPNtvmCcoMKgKhOBUqpC8wpHaoDJafk8eW50QfY7ygAS-3I35IzV_c8opvecYzQqihgdm8q8E6_3aF4JkGMtxyQShF3hXJ2iHoqjeqk78F-U0JB_MxAUkNweAmAYp20n_YuGjQQvKN0p-YqhEQvQV0wBFIkaa3t_WEcFTy6Vf9jnlYbPT4m6q27Ib82HcMeOQyfq7Lr1e-4tiZ4Sih-6GOjC78n3lcSJlv98-D4_3bU3FhuaWN4dupCf66uoCQVugKh_VswI';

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
     * Gibt die URL für das Profilbild zurück.
     */
    getProfileImageUrl(entry: LeaderboardEntryDto): string {
        if (entry.hasProfileImage) {
            return this.leaderboardService.getProfileImageUrl(entry.id);
        }
        return this.defaultProfileImageUrl;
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
