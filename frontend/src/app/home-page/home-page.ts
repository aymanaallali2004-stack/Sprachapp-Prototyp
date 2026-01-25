import { Component, OnInit, inject } from '@angular/core';
import { CommonModule } from '@angular/common';
import { RouterModule, Router } from '@angular/router';
import { ProgressService } from '../progress/progress.service';
import { ProfileService } from '../profile/profile.service';
import { ProgressDto } from '../progress/progress.dto';
import { ProfileDto } from '../profile/profile.dto';
import { StreakComponent } from '../streak/streak';
import { StreakService } from '../streak/streak.service';
import { VocabularyDTO } from '../interfaces/VocabularyDTO';
import { AchievementsComponent } from '../achievements/achievements';
import { BeginnerCourseService } from '../beginnerCourse/beginner-course.service';

@Component({
  selector: 'app-home-page',
  standalone: true,
  templateUrl: './home-page.html',
  styleUrl: './home-page.css',
  imports: [CommonModule, RouterModule, StreakComponent, AchievementsComponent]
})
export class HomePage implements OnInit {

  userId: number = Number(localStorage.getItem('userId')); // später aus Token / Login holen
  progress?: ProgressDto;
  profile?: ProfileDto;
  errorMsg: string = '';

  learnedVocabulary: VocabularyDTO[] | null = null;

  completedCoursesCount = 0;

  showStreakWarning = false;
  snackbarVisible = false;
  snackbarMessage = '';

  constructor(
    private progressService: ProgressService,
    private profileService: ProfileService,
    private streakService: StreakService,
    private router: Router,
  ) { }

  private host = inject(BeginnerCourseService);

  ngOnInit(): void {
    if (!this.userId || isNaN(this.userId)) {
      console.warn('No userId found in localStorage, redirecting to login');
      this.router.navigate(['/auth/login']);
      return;
    }

    console.log('Homepage checking userId from localStorage:', localStorage.getItem('userId'));
    console.log('Homepage parsed userId:', this.userId);
    this.loadData();
    this.loadCompletedCoursesCount();
    this.getLearnedWords();
  }

  continueLearning() {
    this.router.navigate(['/lektionsauswahl']);
    return;
  }

  navigateToLanguage(language: string) {
    localStorage.setItem('selectedLanguage', language);
    this.router.navigate(['/lektionsauswahl']);
  }

  // Diese Methode lädt die Anzahl an gelernten Vokabeln, in dem es den progressService aufruft.
  // Dann wird die Variabel wordsLearned aktualisiert, auf den aktuellen Stand des Users.
  loadLearnedWords() {
    this.progressService.numberOfWordsLearned(this.userId).subscribe({
      next: (wordsLearned) => {
        console.log('Wird geladen!', wordsLearned);
        if (this.progress) {
          this.progress.wordsLearned = wordsLearned;
        }
      },
      error: (err) => console.error('Fehler beim Laden', err)
    });
  }

  //Methode holt sich die Vokabeln für beide Sprachen und merged sie
  getLearnedWords() {
    // Wir holen explizit Englisch und Französisch
    const english$ = this.progressService.getLearnedWords(this.userId, 'English');
    const french$ = this.progressService.getLearnedWords(this.userId, 'French');

    // forkJoin wartet, bis beide Observables fertig sind
    import('rxjs').then(({ forkJoin }) => {
      forkJoin([english$, french$]).subscribe({
        next: ([englishWords, frenchWords]) => {
          // Arrays zusammenfügen
          const allWords = [...englishWords, ...frenchWords];
          // Optional: Mischen oder Sortieren? Hier nehmen wir einfach die ersten 10
          this.learnedVocabulary = allWords.slice(0, 10);
        },
        error: (err) => console.error('Fehler beim Laden der Vokabeln', err)
      });
    });
  }

  loadData(): void {
    this.errorMsg = '';

    // Check Streak for Warning
    this.streakService.getStreak(this.userId).subscribe({
      next: (s) => {
        if (s.lastActiveDate) {
          const today = new Date().toISOString().split('T')[0];
          this.showStreakWarning = s.lastActiveDate !== today;
        } else {
          // No activity yet, maybe show warning to start?
          this.showStreakWarning = true;
        }
      },
      error: (err) => console.error('Error checking streak', err)
    });

    this.progressService.getProgress(this.userId).subscribe({
      next: (p) => {
        console.log('Progress data received:', p);
        this.progress = p;
        this.loadLearnedWords();
      },
      error: (err) => {
        console.error('Error loading progress', err);
        this.errorMsg = 'Failed to load progress: ' + (err.message || JSON.stringify(err));
      }
    });

    this.profileService.getProfile().subscribe({
      next: (pr) => this.profile = pr,
      error: (err) => console.error('Error loading profile', err)
    });
  }

  calculateProgressForBeginnerCourse() {
    return this.host.calculateProgress();
  }

  calculateMaxForBeginnerCourse() {
    return this.host.calculateMax();
  }

  loadCompletedCoursesCount() {
    this.host.getCompletedCourses(this.userId).subscribe({
      next: (courses) => {
        this.completedCoursesCount = Array.isArray(courses) ? courses.length : 0;
      },
      error: (err) => console.error('Fehler beim Laden completed count', err)
    });
  }

}
