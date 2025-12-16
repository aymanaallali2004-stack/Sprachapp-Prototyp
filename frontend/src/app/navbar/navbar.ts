// Importiert grundlegende Angular-Funktionen
import { Component, HostListener } from '@angular/core';
// RouterModule ermöglicht routerLink, routerLinkActive usw.
import {RouterModule} from '@angular/router';
// CommonModule enthält Direktiven wie *ngIf, *ngFor usw.
import {CommonModule} from '@angular/common';
import { AuthService } from '../auth/auth.service';

@Component({
  selector: 'app-navbar',
  imports: [CommonModule, RouterModule],
  templateUrl: './navbar.html',
  standalone: true,
  styleUrl: './navbar.css'
})
export class Navbar {

  // Boolean, der steuert, ob das Menü angezeigt wird
  isMenuOpen = false;

  constructor(public auth: AuthService) {}

  // Wird aufgerufen, wenn auf den Avatar / Button geklickt wird
  toggleMenu() {
    this.isMenuOpen = !this.isMenuOpen;
  }

  // Logout ruft jetzt den AuthService auf
  logout() {
    this.auth.logout();
    console.log('logout clicked');
  }

  // Klicks außerhalb schließen das Menü
  @HostListener('document:click', ['$event'])
  onDocumentClick(event: MouseEvent) {
    const target = event.target as HTMLElement;
    const inside = target.closest('app-navbar');
    if (!inside) {
      this.isMenuOpen = false;
    }
  }

}
