// Importiert grundlegende Angular-Funktionen
import { Component, HostListener, OnDestroy, OnInit } from '@angular/core';
// RouterModule ermöglicht routerLink, routerLinkActive usw.
import { RouterModule } from '@angular/router';
// CommonModule enthält Direktiven wie *ngIf, *ngFor usw.
import { CommonModule } from '@angular/common';
import { HttpClient } from '@angular/common/http';
import {Router} from '@angular/router';
import { AuthService } from '../auth/auth.service';

@Component({
  selector: 'app-navbar',
  imports: [CommonModule, RouterModule],
  templateUrl: './navbar.html',
  standalone: true,
  styleUrl: './navbar.css',
})
export class Navbar implements OnInit, OnDestroy {

  // Boolean, der steuert, ob das Menü angezeigt wird
  isMenuOpen = false;
  isMobileDropdownOpen = false;

  // Default Bild (Fallback)
  private readonly defaultProfileImageUrl =
    'https://lh3.googleusercontent.com/aida-public/AB6AXuBQtLcMPNtvmCcoMKgKhOBUqpC8wpHaoDJafk8eW50QfY7ygAS-3I35IzV_c8opvecYzQqihgdm8q8E6_3aF4JkGMtxyQShF3hXJ2iHoqjeqk78F-U0JB_MxAUkNweAmAYp20n_YuGjQQvKN0p-YqhEQvQV0wBFIkaa3t_WEcFTy6Vf9jnlYbPT4m6q27Ib82HcMeOQyfq7Lr1e-4tiZ4Sih-6GOjC78n3lcSJlv98-D4_3bU3FhuaWN4dupCf66uoCQVugKh_VswI';

  // aktuell geladenes Profilbild vom Backend (Blob URL)
  profileImageUrl?: string;

  // URL vom Spring-Boot Backend
  private readonly apiUrl = 'http://localhost:8080/api/profile/image';

  constructor(public auth: AuthService, private http: HttpClient,
              protected router: Router) {}

  ngOnInit(): void {
    // Beim Start einmal laden
    this.loadProfileImage();

    // Wenn auf der Profilseite ein neues Bild gespeichert/gelöscht wurde, laden wir hier neu
    window.addEventListener('profile-image-updated', this.onProfileImageUpdated);
  }

  ngOnDestroy(): void {
    window.removeEventListener('profile-image-updated', this.onProfileImageUpdated);
    this.revokeObjectUrl(this.profileImageUrl);
  }

  // kleines Helper: Hintergrundbild für den Kreis
  get avatarBackgroundImage(): string {
    const url = this.profileImageUrl ?? this.defaultProfileImageUrl;
    return `url("${url}")`;
  }

  // Event-Handler als Arrow-Function, damit removeEventListener sauber klappt
  private onProfileImageUpdated = () => {
    this.loadProfileImage();
  };

  // Profilbild vom Backend laden (als Blob)
  private loadProfileImage(): void {
    // Cache-Bust, damit man nach Upload nicht kurz das alte Bild aus Cache sieht
    const cb = Date.now();

    this.http
      .get(`${this.apiUrl}?cb=${cb}`, { responseType: 'blob', observe: 'response' })
      .subscribe({
        next: (res) => {
          if (!res.body) {
            this.setProfileImageUrl(undefined);
            return;
          }
          const objectUrl = URL.createObjectURL(res.body);
          this.setProfileImageUrl(objectUrl);
        },
        error: (err) => {
          // 404 = kein Profilbild -> Default anzeigen
          if (err?.status === 404) {
            this.setProfileImageUrl(undefined);
            return;
          }
          // 401/403 = nicht eingeloggt / Token Problem -> Default anzeigen (und nicht crashen)
          if (err?.status === 401 || err?.status === 403) {
            this.setProfileImageUrl(undefined);
            return;
          }
          console.error('Error loading navbar profile image:', err);
          this.setProfileImageUrl(undefined);
        },
      });
  }

  private setProfileImageUrl(nextUrl?: string): void {
    if (this.profileImageUrl && this.profileImageUrl !== nextUrl) {
      this.revokeObjectUrl(this.profileImageUrl);
    }
    this.profileImageUrl = nextUrl;
  }

  private revokeObjectUrl(url?: string): void {
    if (!url) return;
    if (url.startsWith('blob:')) {
      URL.revokeObjectURL(url);
    }
  }

  // Wird aufgerufen, wenn auf den Avatar / Button geklickt wird
  toggleMenu() {
    this.isMenuOpen = !this.isMenuOpen;
  }

  toggleDropdown(){
    this.isMobileDropdownOpen = !this.isMobileDropdownOpen;
  }

  // Logout ruft jetzt den AuthService auf
  logout() {
    console.log('logout clicked');
    this.auth.logout();
    // nach Logout Avatar zurücksetzen
    this.setProfileImageUrl(undefined);
  }

  // Klicks außerhalb schließen das Menü
  @HostListener('document:click', ['$event'])
  onDocumentClick(event: MouseEvent) {
    const target = event.target as HTMLElement;
    const inside = target.closest('app-navbar');
    if (!inside) {
      this.isMenuOpen = false;
      this.isMobileDropdownOpen = false;
    }
  }

    protected readonly RouterModule = RouterModule;
}
