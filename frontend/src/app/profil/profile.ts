import { Component, OnDestroy, OnInit, ViewChild, ElementRef, inject } from '@angular/core';
import { CommonModule } from '@angular/common';
// backend mit HttpClient aufrufen, HTTP requests (GET, POST)
import { HttpClient } from '@angular/common/http';

// interface erkaert wie JSON von backend aussieht, gleiche Felder wie ProfileDto
export interface Profile {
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
  imports: [CommonModule],
  templateUrl: './profile.html',
  styleUrl: './profile.css'
})
export class Profile implements OnInit, OnDestroy {
  // hier kommen Daten von Backend
  profile?: Profile;
  learnedWords: number = 0;                  // default: 0 → locked
  wordLevels: number[] = [50, 100, 150, 200, 300];  //achievements array mit Schwellenwerte
  private http = inject(HttpClient);
  // URL von Spring-Boot-Backend um backend aufzurufen
  private apiUrl = 'http://localhost:8080/api/profile';

  // Profilbild: Standardbild (Fallback, falls User keins hat)
  private readonly defaultProfileImageUrl =
    'https://lh3.googleusercontent.com/aida-public/AB6AXuBQtLcMPNtvmCcoMKgKhOBUqpC8wpHaoDJafk8eW50QfY7ygAS-3I35IzV_c8opvecYzQqihgdm8q8E6_3aF4JkGMtxyQShF3hXJ2iHoqjeqk78F-U0JB_MxAUkNweAmAYp20n_YuGjQQvKN0p-YqhEQvQV0wBFIkaa3t_WEcFTy6Vf9jnlYbPT4m6q27Ib82HcMeOQyfq7Lr1e-4tiZ4Sih-6GOjC78n3lcSJlv98-D4_3bU3FhuaWN4dupCf66uoCQVugKh_VswI';

  // aktuell geladenes Profilbild vom Backend (Blob URL)
  profileImageUrl?: string;

  // Vorschau, bevor wir speichern (Blob URL)
  profileImagePreviewUrl?: string;
  selectedProfileImageFile?: File;

  // leichte UI Meldungen
  profileImageError?: string;
  profileImageSuccess?: string;

  // Input wird "unsichtbar" bleiben, wir klicken ihn per Button
  @ViewChild('profileImageFileInput')
  profileImageFileInput?: ElementRef<HTMLInputElement>;

  // wenn seite geladen wird, dann wird Data damit von backend geholt
  ngOnInit(): void {
    this.loadProfile();
    this.loadProfileImage();
  }

  ngOnDestroy(): void {
    // Cleanup damit wir keine Memory-Leaks durch Object-URLs haben
    this.revokeObjectUrl(this.profileImageUrl);
    this.revokeObjectUrl(this.profileImagePreviewUrl);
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

  // Hilfsmethode: URL fürs Avatar-Background-Image
  get avatarBackgroundImage(): string {
    const url = this.profileImageUrl ?? this.defaultProfileImageUrl;
    return `url("${url}")`;
  }

  // Profilbild vom Backend laden (als Blob)
  loadProfileImage(): void {
    this.profileImageError = undefined;
    this.profileImageSuccess = undefined;

    // Cache-Bust, damit nach Refresh nicht kurz ein altes Bild aus Cache kommt
    const cb = Date.now();

    this.http
      .get(`${this.apiUrl}/image?cb=${cb}`, {
        responseType: 'blob',
        observe: 'response',
      })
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
          // 404 = User hat noch kein Profilbild → wir zeigen das Standardbild
          if (err?.status === 404) {
            this.setProfileImageUrl(undefined);
            return;
          }
          console.error('Error loading profile image:', err);
          this.profileImageError = 'Profilbild konnte nicht geladen werden.';
        },
      });
  }

  // Button klickt das versteckte Input Feld
  onChooseProfileImage(): void {
    this.profileImageError = undefined;
    this.profileImageSuccess = undefined;
    this.profileImageFileInput?.nativeElement?.click();
  }

  // wenn Datei ausgewählt wurde → validieren + Vorschau anzeigen
  onProfileImageSelected(event: Event): void {
    this.profileImageError = undefined;
    this.profileImageSuccess = undefined;

    const input = event.target as HTMLInputElement;
    const file = input.files?.[0];

    if (!file) {
      this.clearProfileImageSelection();
      return;
    }

    const maxBytes = 5 * 1024 * 1024; // 5 MB
    const allowedExtensions = ['jpg', 'jpeg', 'png', 'gif'];
    const ext = (file.name.split('.').pop() ?? '').toLowerCase();

    if (!allowedExtensions.includes(ext)) {
      this.profileImageError = 'Nur .jpg, .jpeg, .png oder .gif sind erlaubt.';
      this.clearProfileImageSelection();
      return;
    }

    if (file.size > maxBytes) {
      this.profileImageError = 'Die Datei ist zu groß. Maximal 5 MB.';
      this.clearProfileImageSelection();
      return;
    }

    // kleine Schutzprüfung: Content-Type muss ein Bild sein
    if (!file.type.startsWith('image/')) {
      this.profileImageError = 'Bitte eine echte Bilddatei auswählen.';
      this.clearProfileImageSelection();
      return;
    }

    this.selectedProfileImageFile = file;

    // alte Preview URL wegwerfen
    this.revokeObjectUrl(this.profileImagePreviewUrl);

    const previewUrl = URL.createObjectURL(file);
    this.setProfileImagePreviewUrl(previewUrl);
  }

  // Upload bestätigen
  onUploadProfileImage(): void {
    this.profileImageError = undefined;
    this.profileImageSuccess = undefined;

    if (!this.selectedProfileImageFile) {
      this.profileImageError = 'Bitte erst eine Datei auswählen.';
      return;
    }

    // Sofortiges UI-Update: wir zeigen das Bild direkt lokal (kein altes Bild mehr)
    // (kleiner Trick: eigene ObjectURL, unabhängig von der Preview)
    const instantUrl = URL.createObjectURL(this.selectedProfileImageFile);
    this.setProfileImageUrl(instantUrl);

    const formData = new FormData();
    formData.append('file', this.selectedProfileImageFile);

    this.http.post(`${this.apiUrl}/image`, formData).subscribe({
      next: () => {
        this.profileImageSuccess = 'Profilbild wurde gespeichert.';

        // Auswahl/Preview zurücksetzen
        this.clearProfileImageSelection();

        // Avatar in Navbar updaten lassen
        window.dispatchEvent(new Event('profile-image-updated'));

        // im Hintergrund nochmal vom Backend holen (damit es 100% aus DB kommt)
        this.loadProfileImage();
      },
      error: (err) => {
        console.error('Error uploading profile image:', err);

        const backendMsg = err?.error?.message || err?.error?.detail;
        const msg: string = backendMsg || 'Upload fehlgeschlagen.';

        this.profileImageError = msg;

        // wenn Upload fehlschlägt, besser wieder Server/Default zeigen
        this.loadProfileImage();
      },
    });
  }

  // Vorschau abbrechen
  onCancelProfileImage(): void {
    this.clearProfileImageSelection();
  }

  // Profilbild entfernen → Standardbild anzeigen
  onRemoveProfileImage(): void {
    this.profileImageError = undefined;
    this.profileImageSuccess = undefined;

    this.http.delete(`${this.apiUrl}/image`).subscribe({
      next: () => {
        this.profileImageSuccess = 'Profilbild wurde entfernt.';
        this.setProfileImageUrl(undefined);

        // Navbar updaten lassen
        window.dispatchEvent(new Event('profile-image-updated'));
      },
      error: (err) => {
        console.error('Error deleting profile image:', err);
        this.profileImageError = 'Profilbild konnte nicht entfernt werden.';
      },
    });
  }

  private clearProfileImageSelection(): void {
    this.selectedProfileImageFile = undefined;
    this.setProfileImagePreviewUrl(undefined);

    // Input zurücksetzen, damit man die gleiche Datei nochmal auswählen kann
    if (this.profileImageFileInput?.nativeElement) {
      this.profileImageFileInput.nativeElement.value = '';
    }
  }

  private setProfileImageUrl(nextUrl?: string): void {
    if (this.profileImageUrl && this.profileImageUrl !== nextUrl) {
      this.revokeObjectUrl(this.profileImageUrl);
    }
    this.profileImageUrl = nextUrl;
  }

  private setProfileImagePreviewUrl(nextUrl?: string): void {
    if (this.profileImagePreviewUrl && this.profileImagePreviewUrl !== nextUrl) {
      this.revokeObjectUrl(this.profileImagePreviewUrl);
    }
    this.profileImagePreviewUrl = nextUrl;
  }

  private revokeObjectUrl(url?: string): void {
    if (!url) return;
    if (url.startsWith('blob:')) {
      URL.revokeObjectURL(url);
    }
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
  onSaveChanges() {
    console.log('Save profile');
    alert('Changes saved');
  }
}
