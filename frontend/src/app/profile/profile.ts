import { Component, OnDestroy, OnInit, ViewChild, ElementRef, inject } from '@angular/core';
import { CommonModule } from '@angular/common';
// backend mit HttpClient aufrufen, HTTP requests (GET, POST)
import { HttpClient, HttpErrorResponse, HttpResponse } from '@angular/common/http';
import { FormsModule } from '@angular/forms';
import { ProgressService } from '../progress/progress.service';
import { RouterLink, Router } from '@angular/router';
import { AchievementsComponent } from '../achievements/achievements';
import { catchError } from 'rxjs/operators';
import { concat, throwError } from 'rxjs';
import { ProfileService } from './profile.service';
import { ProfileDto, VisitedCourseDto, CourseDto, SwitchCourseRequest, AddCourseRequest } from './profile.dto';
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
  totalXp: number;
  learnedWords: number;
}

@Component({
  // component name
  selector: 'app-profile',
  standalone: true,
  imports: [CommonModule, AchievementsComponent, RouterLink, FormsModule],
  templateUrl: './profile.html',
  styleUrl: './profile.css'
})
export class Profile implements OnInit, OnDestroy {
  // hier kommen Daten von Backend

  userId: number = Number(localStorage.getItem('userId')); // später aus Token / Login holen
  //profile?: Profile;
  profile?: ProfileDto;
  learnedWords: number = 0;                  // default: 0 → locked
  wordLevels: number[] = [50, 100, 150, 200, 300];  //achievements array mit Schwellenwerte
  private http = inject(HttpClient);
  private profileService = inject(ProfileService);
  private authService = inject(AuthService);
  // URL von Spring-Boot-Backend um backend aufzurufen
  private apiUrl = 'http://localhost:8080/api/profile';

  // Language Management
  userLanguages: VisitedCourseDto[] = [];
  availableCourses: CourseDto[] = [];

  // Modals state
  showSwitchModal = false;
  showConfirmModal = false;
  modalMode: 'ADD' | 'SWITCH' = 'SWITCH';

  selectedOldCourseId?: number;
  selectedNewCourseId?: number;

  switchError?: string;

  constructor(private progressService: ProgressService, private router: Router) {
  }

  // Snackbar (Template erwartet diese Felder)
  snackbarVisible = false;
  snackbarMessage = '';
  private snackbarTimer?: number;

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

  ngOnInit(): void {
    const idStr = localStorage.getItem('userId');
    if (idStr) {
      this.userId = parseInt(idStr, 10);
    }
    this.loadProfile();
    this.loadProfileImage();
    this.loadUserLanguages();
    this.loadAllCourses();
  }

  ngOnDestroy(): void {
    this.revokeObjectUrl(this.profileImageUrl);
    this.revokeObjectUrl(this.profileImagePreviewUrl);

    if (this.snackbarTimer) {
      window.clearTimeout(this.snackbarTimer);
    }
  }

  loadLearnedWords() {
    this.progressService.numberOfWordsLearned(this.userId).subscribe({
      next: (wordsLearned) => {
        console.log('Wird geladen!', wordsLearned);

        this.learnedWords = wordsLearned;

        if (this.profile) {
          this.profile.learnedWords = wordsLearned;
        }
      },
      error: (err) => console.error('Fehler beim Laden', err)
    });
  }
  loadProfile(): void {
    this.http.get<Profile>(this.apiUrl).subscribe({
      next: (data: Profile) => {
        this.profile = data;
        this.loadLearnedWords();
      },
      error: (err: any) => {
        console.error('Error loading profile:', err);
        this.showSnackbar('Profil konnte nicht geladen werden.');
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

    this.profileService.getProfileImage(cb)
      .subscribe({
        next: (res: HttpResponse<Blob>) => {
          if (!res.body) {
            this.setProfileImageUrl(undefined);
            return;
          }
          const objectUrl = URL.createObjectURL(res.body);
          this.setProfileImageUrl(objectUrl);
        },
        error: (err: any) => {
          if (err?.status === 404) {
            this.setProfileImageUrl(undefined);
            return;
          }
          console.error('Error loading profile image:', err);
          this.profileImageError = 'Profilbild konnte nicht geladen werden.';
        },
      });
  }

  onChooseProfileImage(): void {
    this.profileImageError = undefined;
    this.profileImageSuccess = undefined;
    this.profileImageFileInput?.nativeElement?.click();
  }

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
      this.showSnackbar(this.profileImageError);
      this.clearProfileImageSelection();
      return;
    }

    if (file.size > maxBytes) {
      this.profileImageError = 'Die Datei ist zu groß. Maximal 5 MB.';
      this.showSnackbar(this.profileImageError);
      this.clearProfileImageSelection();
      return;
    }

    if (!file.type.startsWith('image/')) {
      this.profileImageError = 'Bitte eine echte Bilddatei auswählen.';
      this.showSnackbar(this.profileImageError);
      this.clearProfileImageSelection();
      return;
    }

    this.selectedProfileImageFile = file;

    // alte Preview URL wegwerfen
    this.revokeObjectUrl(this.profileImagePreviewUrl);

    const previewUrl = URL.createObjectURL(file);
    this.setProfileImagePreviewUrl(previewUrl);
  }

  onUploadProfileImage(): void {
    this.profileImageError = undefined;
    this.profileImageSuccess = undefined;

    if (!this.selectedProfileImageFile) {
      this.profileImageError = 'Bitte erst eine Datei auswählen.';
      this.showSnackbar(this.profileImageError);
      return;
    }

    // sofortiges UI Update: lokal anzeigen, damit kein "altes Bild" kurz sichtbar bleibt
    const instantUrl = URL.createObjectURL(this.selectedProfileImageFile);
    this.setProfileImageUrl(instantUrl);

    const formData = new FormData();
    formData.append('file', this.selectedProfileImageFile);

    this.profileService.uploadProfileImage(formData).subscribe({
      next: () => {
        this.profileImageSuccess = 'Profilbild wurde gespeichert.';
        this.showSnackbar('Profilbild gespeichert.');

        this.clearProfileImageSelection();

        // Navbar updaten lassen
        window.dispatchEvent(new Event('profile-image-updated'));

        // und nochmal vom Backend holen (damit es aus der DB kommt)
        this.loadProfileImage();
      },
      error: (err: any) => {
        console.error('Error uploading profile image:', err);

        const backendMsg = err?.error?.message || err?.error?.detail;
        const msg: string = backendMsg || 'Upload fehlgeschlagen.';

        this.profileImageError = msg;
        this.showSnackbar(msg);

        // bei Fehler wieder echten Stand holen
        this.loadProfileImage();
      },
    });
  }

  onCancelProfileImage(): void {
    this.clearProfileImageSelection();
  }

  onRemoveProfileImage(): void {
    this.profileImageError = undefined;
    this.profileImageSuccess = undefined;

    this.profileService.deleteProfileImage().subscribe({
      next: () => {
        this.profileImageSuccess = 'Profilbild wurde entfernt.';
        this.showSnackbar('Profilbild entfernt.');

        this.setProfileImageUrl(undefined);

        // Navbar updaten lassen
        window.dispatchEvent(new Event('profile-image-updated'));
      },
      error: (err: any) => {
        console.error('Error deleting profile image:', err);
        this.profileImageError = 'Profilbild konnte nicht entfernt werden.';
        this.showSnackbar(this.profileImageError);
      },
    });
  }

  closeSnackbar(): void {
    this.snackbarVisible = false;
  }

  private showSnackbar(message: string): void {
    this.snackbarMessage = message;
    this.snackbarVisible = true;

    if (this.snackbarTimer) {
      window.clearTimeout(this.snackbarTimer);
    }

    this.snackbarTimer = window.setTimeout(() => {
      this.snackbarVisible = false;
    }, 3000);
  }

  private clearProfileImageSelection(): void {
    this.selectedProfileImageFile = undefined;
    this.setProfileImagePreviewUrl(undefined);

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

  // Language Logic
  loadUserLanguages() {
    this.profileService.getUserLanguages().subscribe({
      next: (langs) => this.userLanguages = langs,
      error: (err) => console.error('Failed to load user languages', err)
    });
  }

  loadAllCourses() {
    this.profileService.getAllCourses().subscribe({
      next: (courses) => this.availableCourses = courses,
      error: (err) => console.error('Failed to load all courses', err)
    });
  }

  openSwitchModal(oldCourseId: number) {
    this.modalMode = 'SWITCH';
    this.selectedOldCourseId = oldCourseId;
    this.selectedNewCourseId = undefined;
    this.switchError = undefined;
    this.showSwitchModal = true;
  }

  openAddModal() {
    this.modalMode = 'ADD';
    this.selectedNewCourseId = undefined;
    this.switchError = undefined;
    this.showSwitchModal = true;
  }

  initiateAction() {
    if (this.modalMode === 'ADD') {
      this.tryAddLanguage();
    } else {
      this.initiateSwitch();
    }
  }

  closeSwitchModal() {
    this.showSwitchModal = false;
    this.selectedOldCourseId = undefined;
    this.selectedNewCourseId = undefined;
  }

  closeConfirmModal() {
    this.showConfirmModal = false;
  }

  initiateSwitch() {
    if (!this.selectedNewCourseId || !this.selectedOldCourseId) return;
    this.trySwitchLanguage(false);
  }

  confirmSwitch() {
    this.trySwitchLanguage(true);
  }

  private tryAddLanguage() {
    if (!this.selectedNewCourseId) return;
    this.switchError = undefined;

    const req: AddCourseRequest = {
      courseId: this.selectedNewCourseId
    };

    this.profileService.addLanguage(req).subscribe({
      next: (updatedLangs) => {
        this.userLanguages = updatedLangs;
        this.showSwitchModal = false;
        this.showSnackbar('Sprache erfolgreich hinzugefügt!');
        this.loadProfile();
      },
      error: (err) => {
        console.error('Add failed', err);
        if (err.status === 409) {
          this.switchError = err.error?.message || 'Diese Sprache hast du bereits.';
        } else {
          this.switchError = 'Fehler beim Hinzufügen der Sprache.';
        }
      }
    });
  }

  private trySwitchLanguage(confirmed: boolean) {
    if (!this.selectedNewCourseId || !this.selectedOldCourseId) return;

    this.switchError = undefined;

    const req: SwitchCourseRequest = {
      fromCourseId: this.selectedOldCourseId,
      toCourseId: this.selectedNewCourseId,
      confirmed: confirmed
    };

    this.profileService.switchLanguage(req).subscribe({
      next: (updatedLangs) => {
        this.userLanguages = updatedLangs;
        this.showSwitchModal = false;
        this.showConfirmModal = false;
        this.showSnackbar('Sprache erfolgreich gewechselt!');

        // Reload profile stats if needed (words learned might change)
        this.loadProfile();
      },
      error: (err) => {
        console.error('Switch failed', err);
        // Check for 409 Conflict
        if (err.status === 409 && err.error?.message === 'Confirmation required') {
          this.showSwitchModal = false;
          this.showConfirmModal = true;
        } else if (err.status === 409) {
          this.switchError = err.error?.message || 'Diese Sprache hast du bereits.';
        } else {
          this.switchError = 'Fehler beim Wechseln der Sprache.';
        }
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

  // Die Methode ruft einen Service auf, der Änderungen entgegennimmt und sie weiter an das Backend leitet.
  onSaveChanges() {
    if (!this.profile) return;

    // Wir definieren die Jobs einzeln, um beim Usernamen eine Sonderbehandlung einzubauen
    const jobs = [
      this.profileService.changeFirstname(this.profile.firstName),
      this.profileService.changeLastname(this.profile.lastName),
      this.profileService.changeUsername(this.profile.username).pipe(
        catchError(err => {
          this.showSnackbar('Der Nutzername ist bereits vergeben oder ungültig.');
          return throwError(() => err);
        })
      ),
      this.profileService.changeBio(this.profile.bio)
    ];

    concat(...jobs).subscribe({
      error: (err) => {
        console.error('Allgemeiner Speicherfehler:', err);
      },
      complete: () => {
        this.showSnackbar('Alle Änderungen erfolgreich gespeichert!');
      }
    });
  }

  isCourseActive(courseId: number): boolean {
    return this.userLanguages.some(l => l.courseId === courseId);
  }

  setLanguage(lang: string) {
    localStorage.setItem('selectedLanguage', lang);
    this.showSnackbar(`Sprache gewechselt zu: ${lang}`);

    if (lang === 'French') {
      this.router.navigate(['/fr-lektionsauswahl']);
    } else {
      this.router.navigate(['/lektionsauswahl']);
    }
  }
  activateCourse(course: VisitedCourseDto) {
    const lang = this.getLanguageFromCourseName(course.courseName);
    localStorage.setItem('selectedLanguage', lang);
    this.showSnackbar(`Sprache gewechselt zu: ${lang}`);

    if (lang === 'French') {
      this.router.navigate(['/fr-lektionsauswahl']);
    } else {
      this.router.navigate(['/lektionsauswahl']);
    }
  }

  private getLanguageFromCourseName(name: string): string {
    const frenchCourses = ['Débutant', 'Avancé', 'Expert'];
    if (frenchCourses.includes(name)) {
      return 'French';
    }
    return 'English';
  }

  onTestXp() {
    this.profileService.addTestXp().subscribe({
      next: () => {
        this.showSnackbar('5 XP hinzugefügt!');
        this.loadProfile();
      },
      error: (err: any) => {
        console.error('Error adding XP:', err);
        this.showSnackbar('Fehler beim Hinzufügen von XP.');
      }
    });
  }

  logout() {
    this.authService.logout();
  }
}
