import { inject, Injectable, signal } from '@angular/core';
import { Router } from '@angular/router';
import { computed } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { AuthService } from '../auth/auth.service';

@Injectable({ providedIn: 'root' })
export class BeginnerCourseService {

  private authService = inject(AuthService);
  private apiUrl = 'http://localhost:8080/api/exercises/beginnerCourse';

  // Signals für den State
  tasks = signal<any[]>([]);
  index = signal(0);
  completed = signal(false);
  clicked = signal<any[]>([]);
  isCorrect = signal<boolean[]>([]);

  maxIndex = 0;

  // Computed Signal: Aktualisiert sich automatisch, wenn tasks oder index sich ändern
  currentTask = computed(() => {
    const currentTasks = this.tasks();
    return currentTasks.length > 0 ? currentTasks[this.index()] : " ";
  });

  constructor(private http: HttpClient, private router: Router) { }

  // Stellt den Fortschritt eines Nutzers wieder her.
  private restoreGameState() {
    const saved = localStorage.getItem(this.getStorageKey());
    // Wenn nichts gespeichert ist, breche ab
    if (!saved) {
      this.resetCompletely();
      return false;
    }

    const data = JSON.parse(saved);

    // 1. Tasks wiederherstellen (falls vorhanden)
    if (data.tasks && Array.isArray(data.tasks) && data.tasks.length > 0) {
      this.tasks.set(data.tasks);
    }

    // 3. Den Rest des States wiederherstellen
    this.index.set(data.index ?? 0);
    this.maxIndex = data.maxIndex ?? 0;

    // Beim 'completed' Signal aufpassen: boolean wiederherstellen
    this.completed.set(data.completed ?? false);

    this.clicked.set(data.clicked || []);
    this.isCorrect.set(data.isCorrect ?? []);

    return true;
  }

  // Lädt die SingleChoiceDTOs aus dem Backend und mappt sie auf das tasks Array.
  loadTasks() {
    this.resetCompletely();

    const wasRestored = this.restoreGameState();

    if (!wasRestored || this.tasks().length === 0) {
      const language = localStorage.getItem('selectedLanguage') || 'English';
      const courseName = language === 'French' ? 'Französisch Anfängerkurs' : 'Anfängerkurs';

      this.http.get<any[]>(this.apiUrl, { params: { courseName } }).subscribe({
        next: (data) => {
          const mappedTasks = data.map(task => ({
            exerciseId: task.exerciseId,
            vocabularyId: task.vocabularyId,
            eType: task.type === 'SingleChoice' ? 'SC' : task.type,
            question: task.question,
            answer: task.answer,
            allSolutions: [task.answer, ...task.falseAnswers]
              .sort(() => Math.random() - 0.5)
          }));

          this.tasks.set(mappedTasks);
          this.saveGameState(); // Sofort speichern, damit die Sortierung fix bleibt
        }
      });
    } else {
      this.loadBackendProgress(); // Auch wenn lokal geladen, checken wir das Backend
    }
  }

  // Speichert den Fortschritt eines Nutzers.
  saveGameState() {
    const state = {
      tasks: this.tasks(),
      index: this.index(),
      maxIndex: this.maxIndex,
      completed: this.completed(),
      clicked: this.clicked(),
      isCorrect: this.isCorrect()
    };
    localStorage.setItem(this.getStorageKey(), JSON.stringify(state));
  }

  // Es ist wichtig, um den Zwischen-Fortschritt für einen Nutzer zu speichern.
  getStorageKey() {
    const userID = this.authService.getUserId();
    const language = localStorage.getItem('selectedLanguage') || 'English';
    return userID ? `quiz_state_user_${userID}_${language}` : `quiz_state_guest_${language}`;
  }

  next() {
    const nextIndex = this.index() + 1;
    const courseID = 1;
    const userID = this.authService.getUserId();

    if (nextIndex < this.tasks().length) {
      if (nextIndex > this.maxIndex) { this.maxIndex = nextIndex }

      this.index.set(nextIndex);
      this.updateBackendProgress(nextIndex); // Speichern im Backend
      this.clicked.update(aktuellesArray => {
        const neuesArray = [...aktuellesArray];
        neuesArray[nextIndex] = " ";
        return neuesArray;
      });
    }
    else {
      this.completed.set(true);
      this.index.set(this.index() + 1);

      this.setCompleted(userID, courseID, true).subscribe({
        next: () => console.log("Lektion abgeschlossen -> completed=true gespeichert"),
        error: (err) => console.error("Fehler beim speichern von completed", err)
      });

      setTimeout(() => {
        this.router.navigate(['/lektionsauswahl']);
        this.reset();
      }, 4000);
    }
    this.saveGameState();
  }

  back() {
    if (this.index() > 0) {
      this.index.set(this.index() - 1);
    }
    this.saveGameState();
  }

  reset() {
    this.index.set(0);
    this.maxIndex = 0;
    this.completed.set(false);
    this.isCorrect.set([]);
    this.clicked.set([]);

    localStorage.removeItem(this.getStorageKey());
  }

  setCompleted(userID: number | null, courseID: number, completed: boolean): Observable<void> {
    return this.http.patch<void>(
      `http://localhost:8080/api/exercises/${userID}/${courseID}/completed`,
      { completed }
    );
  }

  // Speichert den Fortschritt (Index) im Backend
  private updateBackendProgress(index: number) {
    const userID = this.authService.getUserId();
    const courseID = 1; // Beginner Course ID

    if (userID) {
      this.http.patch(`http://localhost:8080/api/exercises/${userID}/${courseID}/progress`, { index })
        .subscribe({
          error: (err) => console.error('Fehler beim Speichern des Fortschritts:', err)
        });
    }
  }

  // Lädt den Fortschritt aus dem Backend
  private loadBackendProgress() {
    const userID = this.authService.getUserId();
    const courseID = 1; // Beginner Course ID

    if (userID) {
      this.http.get<number>(`http://localhost:8080/api/exercises/${userID}/${courseID}/progress`)
        .subscribe({
          next: (index) => {
            if (index > this.index()) {
              this.index.set(index);
              if (index > this.maxIndex) {
                this.maxIndex = index;
              }
              this.saveGameState();
            }
          },
          error: (err) => console.error('Fehler beim Laden des Fortschritts:', err)
        });
    }
  }

  getCompletedCourses(userId: number): Observable<any[]> {
    return this.http.get<any[]>(
      `http://localhost:8080/api/exercises/${userId}/completedCourses`
    );
  }

  // Berechnet den Fortschritt von den geladenen Aufgaben.
  calculateProgress(): number {
    const progress = Math.floor((this.index()) / this.tasks().length * 100);
    if (!progress) {
      return 0;
    }
    else
      return progress;
  }

  //Berechnet das Maximum anhand der geladenen Daten.
  calculateMax(): number {
    const max = Math.floor((this.maxIndex) / this.tasks().length * 100);
    if (!max) {
      return 0;
    }
    else
      return max;
  }

  // Updatet das isCorrect-Array, dass für das weiter clicken in dem Kurs ist.
  updateIsCorrectArray() {
    const arr = [...this.isCorrect()];
    arr[this.index()] = true;
    this.isCorrect.set(arr);
    this.saveGameState();
  }

  logout() {
    this.resetCompletely();
    localStorage.clear();
  }

  resetCompletely() {
    this.tasks.set([]);
    this.index.set(0);
    this.maxIndex = 0;
    this.completed.set(false);
    this.clicked.set([]);
    this.isCorrect.set([]);
  }
}
