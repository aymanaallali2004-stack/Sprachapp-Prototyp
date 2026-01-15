// Importiert grundlegende Angular-Funktionen
import { Component } from '@angular/core';
// Router wird für Navigation benötigt
// RouterModule ermöglicht routerLink, routerLinkActive usw.
import { Router, RouterModule } from '@angular/router';
// CommonModule enthält Direktiven wie *ngIf, *ngFor usw.
import { CommonModule } from '@angular/common'; // Import CommonModule
import { AuthService } from '../auth/auth.service';

@Component({
  standalone: true,
  selector: 'app-lektionsauswahl',
  templateUrl: './lektionsauswahl.html',
  styleUrls: ['./lektionsauswahl.css'],
  imports: [CommonModule, RouterModule]
})
export class Lektionsauswahl {
  selectedLanguage: string = 'English';

  constructor(private router: Router, private authService: AuthService) {
    this.selectedLanguage = localStorage.getItem('selectedLanguage') || 'English';
  }
  navigateTo(route: string, language: string = 'English') {
    localStorage.setItem('selectedLanguage', language);

    // Cache leeren, damit neue Wörter geladen werden (wichtig beim Sprachwechsel!)
    const userId = this.authService.getUserId();
    if (userId) {
      localStorage.removeItem(`quiz_state_user_${userId}`);
    } else {
      localStorage.removeItem('quiz_state_guest');
    }

    this.router.navigate([route]);
  }
}
