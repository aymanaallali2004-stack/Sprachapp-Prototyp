import { Injectable, signal } from '@angular/core';
import { Router } from '@angular/router';
import {computed} from '@angular/core';
import {HttpClient} from '@angular/common/http';

@Injectable({ providedIn: 'root' })
export class AufgabenService {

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

  constructor(private http: HttpClient, private router: Router) {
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
    if (nextIndex < this.tasks().length) {
      if(nextIndex>this.maxIndex) {this.maxIndex=nextIndex}
      this.index.set(nextIndex);
    } else {
        this.completed.set(true);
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

  calculateProgress(): number{
    return Math.floor((this.index()) / this.tasks().length * 100);
  }

  calculateMax(): number {
    return Math.floor((this.maxIndex) / this.tasks().length * 100);
  }
}
