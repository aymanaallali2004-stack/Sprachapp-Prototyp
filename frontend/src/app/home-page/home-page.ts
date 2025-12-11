import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common'; // Import CommonModule
import { ProgressService } from '../progress/progress.service'
import { ProfileService } from '../profil/profile.service';
import { ProgressDto } from '../progress/progress.dto';
import { ProfileDto } from '../profil/profile.dto';
import {StreakComponent} from '../streak/streak';
import { StreakService } from '../streak/streak.service';

@Component({
  selector: 'app-home-page',
  standalone: true,
  templateUrl: './home-page.html',
  imports: [CommonModule, StreakComponent] // Add CommonModule here
})
export class HomePage implements OnInit {

  userId: number = Number(localStorage.getItem('userId'));                     // später aus Token / Login holen
  progress?: ProgressDto;
  profile?: ProfileDto;
  errorMsg: string = '';

  showStreakWarning = false;

  constructor(
    private progressService: ProgressService,
    private profileService: ProfileService,
    private streakService: StreakService // Injected
  ) {}

  ngOnInit(): void {
    console.log('Homepage checking userId from localStorage:', localStorage.getItem('userId'));
    console.log('Homepage parsed userId:', this.userId);
    this.loadData();
  }

  loadData(): void {
    this.errorMsg = '';
    
    // Check Streak for Warning
    this.streakService.getStreak(this.userId).subscribe({
      next: (s) => {
        if (s.lastActiveDate) {
          const today = new Date().toISOString().split('T')[0];
          this.showStreakWarning = s.lastActiveDate !== today;
        } else {
           // No activity yet, maybe show warning to start?
           this.showStreakWarning = true;
        }
      },
      error: (err) => console.error('Error checking streak', err)
    });

    this.progressService.getProgress(this.userId).subscribe({
      next: (p) => {
        console.log('Progress data received:', p);
        this.progress = p;
      },
      error: (err) => {
        console.error('Error loading progress', err);
        this.errorMsg = 'Failed to load progress: ' + (err.message || JSON.stringify(err));
      }
    });

    this.profileService.getProfile(this.userId).subscribe({
      next: (pr) => this.profile = pr,
      error: (err) => console.error('Error loading profile', err)
    });
  }

  continueLearning(): void {
    // z.B. Router-Navigation
    // this.router.navigate(['/lessons', 'next']);
    console.log('continue learning clicked');
  }
}
