import { Component, OnInit, inject } from '@angular/core';
import { CommonModule } from '@angular/common';
import { HttpClientModule } from '@angular/common/http';

import { AchievementsComponent } from '../achievements/achievements';
import { ProfileService } from './profile.service';
import { ProfileDto } from './profile.dto';
import { AuthService } from '../auth/auth.service';

// interface erkaert wie JSON von backend aussieht, gleiche Felder wie ProfileDto
export interface Profile {
  id: number; // Add ID field
  firstName: string;
  lastName: string;
  username: string;
  bio: string;
  level: number;
  currentXp: number;
  levelXp: number;
  learnedWords: number;
}

@Component({
  // component name
  selector: 'app-profile',
  standalone: true,
  imports: [CommonModule, HttpClientModule, AchievementsComponent],
  templateUrl: './profile.html',
  styleUrl: './profile.css'
})
export class Profile implements OnInit {
  profile?: ProfileDto;
  learnedWords: number = 0;                  // default: 0 → locked
  wordLevels: number[] = [50, 100, 150, 200, 300];  //achievements array mit Schwellenwerte
  private profileService = inject(ProfileService);
  private authService = inject(AuthService);

  // userId from local storage/auth service
  userId?: number;


  // wenn seite geladen wird, dann wird Data damit von backend geholt
  ngOnInit(): void {
    const idStr = localStorage.getItem('userId');
    if (idStr) {
      this.userId = parseInt(idStr, 10);
    }
    this.loadProfile();
  }

  loadProfile(): void {
    this.profileService.getProfile().subscribe({
      next: (data) => {
        this.profile = data;
        this.learnedWords = data.learnedWords ?? 0;
        console.log('Profile loaded:', data);
      },
      error: (err) => {
        console.error('Error loading profile:', err);
      }
    });
  }

  //  für XP Balken
  get xpPercent(): number {
    if (!this.profile || this.profile.levelXp === 0) {
      return 0;
    }
    return (this.profile.currentXp / this.profile.levelXp) * 100;
  }
  // save changes button methoden
  // TODO: PUT der POST Anfrage an Backend spaeter
  snackbarVisible = false;
  snackbarMessage = '';

  showSnackbar(message: string) {
    this.snackbarMessage = message;
    this.snackbarVisible = true;

    setTimeout(() => {
      this.snackbarVisible = false;
    }, 2000); // disappear after 3 sec
  }

  onSaveChanges() {
    this.showSnackbar("Benutzerdaten gespeichert!");
  }
}
