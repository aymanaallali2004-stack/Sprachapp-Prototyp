import { Component, OnInit, inject } from '@angular/core';
import { CommonModule } from '@angular/common';
// backend mit HttpClient aufrufen, HTTP requests (GET, POST)
import { HttpClient, HttpClientModule } from '@angular/common/http';

import { AchievementsComponent } from '../achievements/achievements';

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
  // hier kommen Daten von Backend
  profile?: Profile;
  learnedWords: number = 0;                  // default: 0 → locked
  wordLevels: number[] = [50, 100, 150, 200, 300];  //achievements array mit Schwellenwerte
  private http = inject(HttpClient);
  // URL von Spring-Boot-Backend um backend aufzurufen
  private apiUrl = 'http://localhost:8080/api/profile';

  // wenn seite geladen wird, dann wird Data damit von backend geholt
  ngOnInit(): void {
    this.loadProfile();
  }

  loadProfile(): void {
    // HTTP GET Anfrage  zu http://localhost:8080/api/profile, <Profile> sagt, dass antwort JSON muss wie interface aussehen
    this.http.get<Profile>(this.apiUrl).subscribe({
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
