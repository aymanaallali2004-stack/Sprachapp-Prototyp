import { Component, OnInit } from '@angular/core';
import { ProgressService } from '../progress/progress.service'
import { ProfileService } from '../profil/profile.service';
import { ProgressDto } from '../progress/progress.dto';
import { ProfileDto } from '../profil/profile.dto';
import {StreakComponent} from '../streak/streak';

@Component({
  selector: 'app-home-page',
  standalone: true,
  templateUrl: './home-page.html',
  imports: [StreakComponent]
})
export class HomePage implements OnInit {

  userId: number = Number(localStorage.getItem('userId'));                     // später aus Token / Login holen
  progress?: ProgressDto;
  profile?: ProfileDto;

  constructor(
    private progressService: ProgressService,
    private profileService: ProfileService
  ) {}

  ngOnInit(): void {
    this.loadData();
  }

  loadData(): void {
    this.progressService.getProgress(this.userId).subscribe({
      next: (p) => this.progress = p,
      error: (err) => console.error('Error loading progress', err)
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
