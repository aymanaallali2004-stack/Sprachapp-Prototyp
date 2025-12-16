import { Component, Input, OnChanges, OnInit, SimpleChanges } from '@angular/core';
import { CommonModule } from '@angular/common';
import { Achievement } from './achievement.model';
import { AchievementService } from './achievement.service';

@Component({
  selector: 'app-achievements',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './achievements.html',
  styleUrls: ['./achievements.css']
})
export class AchievementsComponent implements OnInit, OnChanges {

  @Input() userId?: number;
  achievements: Achievement[] = [];
  loading = true;

  constructor(private achievementService: AchievementService) {}

  ngOnInit(): void {
    if (this.userId) {
      this.loadAchievements();
    }
  }

  ngOnChanges(changes: SimpleChanges): void {
      if (changes['userId'] && this.userId) {
          this.loadAchievements();
      }
  }

  loadAchievements(): void {
    if (!this.userId) return;
    
    this.loading = true;
    this.achievementService.getAchievements(this.userId).subscribe({
      next: (data) => {
        this.achievements = data;
        this.loading = false;
      },
      error: (err) => {
        console.error('Failed to load achievements', err);
        this.loading = false;
      }
    });
  }
}
