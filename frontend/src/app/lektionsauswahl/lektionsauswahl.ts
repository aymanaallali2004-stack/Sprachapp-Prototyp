// Importiert grundlegende Angular-Funktionen
import { Component } from '@angular/core';
// Router wird für Navigation benötigt
import { Router } from '@angular/router';
// RouterModule ermöglicht routerLink, routerLinkActive usw.
import { RouterModule } from '@angular/router';
// CommonModule enthält Direktiven wie *ngIf, *ngFor usw.
import { CommonModule } from '@angular/common';

@Component({
  standalone: true,
  selector: 'app-lektionsauswahl',
  templateUrl: './lektionsauswahl.html',
  styleUrls: ['./lektionsauswahl.css'],
  imports: [CommonModule, RouterModule]
})
export class Lektionsauswahl {
  constructor(private router: Router) { }
  // Sobald das auf einen Button geklickt wird "navigateTo('/..')" aufgerufen, der die Route schon bereitstellt
  navigateTo(route: string, language: string = 'English') {
    localStorage.setItem('selectedLanguage', language);
    this.router.navigate([route]);
  }
}
