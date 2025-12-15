// src/app/streak/streak.ts
import { Component, Input, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { StreakService } from './streak.service';
import { StreakModel } from './streak.model';

/**
 * Komponente zur Anzeige des Benutzer-Streaks und zur Handhabung täglicher Check-ins.
 */
@Component({
  selector: 'app-streak',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './streak.html',
  styleUrls: ['./streak.css']
})
export class StreakComponent implements OnInit {

  @Input() userId!: number;

  streak: StreakModel | null = null;
  loading = false;
  error: string | null = null;
  showSuccess = false;

  constructor(private streakService: StreakService) {}

  ngOnInit(): void {
    this.loadStreak();
  }

  private loadStreak(): void {
    this.loading = true;
    this.error = null;

    this.streakService.getStreak(this.userId).subscribe({
      next: (s) => {
        this.streak = s;
        this.loading = false;
      },
      error: (err) => {
        console.error(err);
        this.error = 'Fehler beim Laden der Streak';
        this.loading = false;
      }
    });
  }

  markDaily(): void {
    this.loading = true;
    this.error = null;
    this.showSuccess = false;

    this.streakService.registerDailyActivity(this.userId).subscribe({
      next: (s) => {
        this.streak = s;
        this.loading = false;
        this.showSuccess = true;
        setTimeout(() => this.showSuccess = false, 3000); // Verstecken nach 3s
      },
      error: (err) => {
        console.error(err);
        this.error = 'Fehler beim Aktualisieren der Streak';
        this.loading = false;
      }
    });
  }
}
