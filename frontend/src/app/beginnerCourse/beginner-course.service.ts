import {inject, Injectable, signal} from '@angular/core';
import { Router } from '@angular/router';
import {computed} from '@angular/core';
import {HttpClient} from '@angular/common/http';
import {AuthService} from '../auth/auth.service';

@Injectable({ providedIn: 'root' })
export class BeginnerCourse {

  private authService = inject(AuthService);
  private apiUrl = 'http://localhost:8080/api/exercises/beginnerCourse';

  // Signals für den State
  tasks = signal<any[]>([]);
  index = signal(0);
  completed = signal(false);
  clicked = signal<any[]>([]);
  isCorrect = signal<boolean []>([]);

  maxIndex = 0;

  // Computed Signal: Aktualisiert sich automatisch, wenn tasks oder index sich ändern
  currentTask = computed(() => {
    const currentTasks = this.tasks();
    return currentTasks.length > 0 ? currentTasks[this.index()] : " ";
  });

  constructor(private http: HttpClient, private router: Router) {
  }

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
      this.http.get<any[]>(this.apiUrl).subscribe({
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
    }
  }

  // Speichert den Fortschritt eines Nutzers.
  saveGameState() {
    const state = {
      tasks: this.tasks(),
      index: this.index(),
      maxIndex: this.maxIndex,
      completed: this.completed,
      clicked: this.clicked(),
      isCorrect: this.isCorrect()
    };
    localStorage.setItem(this.getStorageKey(), JSON.stringify(state));
  }

  // Es ist wichtig, um den Zwischen-Fortschritt für einen Nutzer zu speichern.
  getStorageKey() {
    const userID = this.authService.getUserId();
    return userID ? `quiz_state_user_${userID}` : 'quiz_state_guest';
  }

  next() {
    const nextIndex = this.index() + 1;
    if (nextIndex < this.tasks().length) {
      if(nextIndex>this.maxIndex) {this.maxIndex=nextIndex}

      this.index.set(nextIndex);
      this.clicked.update(aktuellesArray => {
        const neuesArray = [...aktuellesArray];
        neuesArray[this.index()] = " ";
        return neuesArray;
      });
    }
    else {
        this.completed.set(true);
        setTimeout(() => {
          this.router.navigate(['/lektionsauswahl']);
          this.reset();
        }, 4000);
    }
    this.saveGameState();
  }


  back() {
    if (this.index() > 0) {
      this.index.set(this.index()-1);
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

  // Berechnet den Fortschritt von den geladenen Aufgaben.
  calculateProgress(): number{
    return Math.floor((this.index()) / this.tasks().length * 100);
  }

  //Berechnet das Maximum anhand der geladenen Daten.
  calculateMax(): number {
    return Math.floor((this.maxIndex) / this.tasks().length * 100);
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
