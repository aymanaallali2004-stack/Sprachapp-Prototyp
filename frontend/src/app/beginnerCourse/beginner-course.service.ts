import { Injectable, signal } from '@angular/core';
import { Router } from '@angular/router';
import {computed} from '@angular/core';
import {HttpClient} from '@angular/common/http';
import {Observable} from 'rxjs';
import {AuthService} from '../auth/auth.service';

@Injectable({ providedIn: 'root' })
export class BeginnerCourseService {

  private apiUrl = 'http://localhost:8080/api/exercises/beginnerCourse';

  // Signals für den State
  tasks = signal<any[]>([]);
  index = signal(0);
  completed = signal(false);

  maxIndex = 0;

  // Computed Signal: Aktualisiert sich automatisch, wenn tasks oder index sich ändern
  currentTask = computed(() => {
    const currentTasks = this.tasks();
    return currentTasks.length > 0 ? currentTasks[this.index()] : " ";
  });

  constructor(private http: HttpClient, private router: Router, private authService: AuthService) {
    this.loadTasks();
  }

  loadTasks() {
    this.http.get<any[]>(this.apiUrl).subscribe({
      next: (data) => {
        // Mapping: Wir wandeln das Backend-Format in das gewünschtes Frontend-Format um
        const mappedTasks = data.map(task => ({
          exerciseId: task.exerciseId,
          vocabularyId: task.vocabularyId,
          eType: task.type === 'SingleChoice' ? 'SC' : task.type,
          question: task.question,
          answer: task.answer,
          falseAnswers: task.falseAnswers
        }));

        this.tasks.set(mappedTasks);
      },
      error: (err) => console.error('Fehler beim Laden der Aufgaben', err)
    });
  }

  next() {
    const nextIndex = this.index() + 1;
    const courseID = 1;
    const userID = this.authService.getUserId();
    if (nextIndex < this.tasks().length) {
      if(nextIndex>this.maxIndex) {this.maxIndex=nextIndex}
      this.index.set(nextIndex);
    } else {
        this.completed.set(true);

        this.setCompleted(userID, courseID, true).subscribe({
          next: () => console.log("Lektion abgeschlossen -> completed=true gespeichert"),
          error: (err) => console.error("Fehler beim speichern von completed", err)
        });

        setTimeout(() => {
          this.router.navigate(['/lektionsauswahl']);
          this.reset();
        }, 4000);
    }
  }

  back() {
    if (this.index() > 0) {
      this.index.set(this.index() - 1);
    }
  }

  reset() {
    this.index.set(0);
    this.completed.set(false);
  }

  setCompleted(userID: number | null, courseID: number, completed: boolean): Observable<void> {
    return this.http.patch<void>(
      `http://localhost:8080/api/exercises/${userID}/${courseID}/completed`,
      { completed }
    );
  }

  calculateProgress(): number{
    return Math.floor((this.index()) / this.tasks().length * 100);
  }

  calculateMax(): number {
    return Math.floor((this.maxIndex) / this.tasks().length * 100);
  }
}
