import { Component, OnInit, inject } from '@angular/core';
import { CommonModule } from '@angular/common';
import { HttpClient, HttpClientModule } from '@angular/common/http';

export interface Profile {
  firstName: string;
  lastName: string;
  username: string;
  location: string;
  bio: string;
  level: number;
  currentXp: number;
  levelXp: number;
}

@Component({
  selector: 'app-profile',
  standalone: true,
  imports: [CommonModule, HttpClientModule],
  templateUrl: './profile.html',
  styleUrl: './profile.css'
})
export class Profile implements OnInit {

  // hier landen die Daten vom Backend
  profile?: Profile;

  // Angular 16/17 Style: inject statt Constructor
  private http = inject(HttpClient);

  // URL von deinem Spring-Boot-Backend
  private apiUrl = 'http://localhost:8080/api/profile';

  ngOnInit(): void {
    this.loadProfile();
  }

  loadProfile(): void {
    this.http.get<Profile>(this.apiUrl).subscribe({
      next: (data) => {
        this.profile = data;
        console.log('Profile loaded:', data);
      },
      error: (err) => {
        console.error('Error loading profile:', err);
      }
    });
  }

  // optional: Prozent für XP-Balken
  get xpPercent(): number {
    if (!this.profile || this.profile.levelXp === 0) {
      return 0;
    }
    return (this.profile.currentXp / this.profile.levelXp) * 100;
  }
}
