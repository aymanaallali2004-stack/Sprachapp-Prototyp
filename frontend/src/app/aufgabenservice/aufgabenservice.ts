import { Injectable, signal } from '@angular/core';
import { Router } from '@angular/router';

@Injectable({ providedIn: 'root' })
export class AufgabenService {

  // TODO: Später mit Backend Daten ersetzen
  private daten = {
    kursId: 'EN_anfaenger',
    tasks: [
      {
        eType: 'MC',
        task: 'Ich will heute abend ein Match veranstalten, hast du lust mitzuspielen? :)',
        askIfCorrect: 'True',
        answers: ['Streichholz', 'Spiel', 'Gegner'],
        falseAnswers: ['Sieg', 'Verloren', 'Herz']
      },
      {
        eType: 'MC',
        task: 'Match',
        askIfCorrect: 'True',
        answers: ['Streichholz', 'Spiel', 'Gegner'],
        falseAnswers: ['Sieg', 'Verloren', 'Herz']
      },
      {
        eType: 'Freitext',
        question: 'Money',
        answer: 'Geld',
        hint: 'G-l-'
      },
      {
        eType: 'SC',
        question: 'Money',
        answer: 'Geld',
        falseAnswers: ['Haben', 'Blau Machen', 'Sein']
      },
      {
        eType: 'SC',
        question: 'Hallo',
        answer: 'Hello',
        falseAnswers: ['Haben', 'Blau Machen', 'Sein']
      },
      {
        eType: 'SC',
        question: 'Yes',
        answer: 'Ja',
        falseAnswers: ['Haben', 'Blau Machen', 'Sein']
      },
      {
        eType: 'Satzbau',
        question: 'Magst du auch Programmieren?',
        answer: 'Do you like Coding too?',
      }
    ]
  }

  constructor(private router: Router) {}

  index = signal(0);
  currentTask = signal(this.daten.tasks[0]);
  taskCount = this.daten.tasks.length
  completed = signal(false);
  maxIndex = 0;

    // Nächste Aufgabe an Host schicken, solange noch Daten vorhanden sind, sonst wird zurückgesetzt
    next() {
      const nextIndex = this.index() + 1;

      if (nextIndex < this.taskCount) {
        if(nextIndex > this.maxIndex){this.maxIndex = nextIndex}
        this.index.set(nextIndex);
        this.currentTask.set(this.daten.tasks[nextIndex]);
      }
      else {
        this.completed.set(true);
        this.index.set(this.index() +1);

        setTimeout(() => {
          this.router.navigate(['/lektionsauswahl']);
          this.completed.set(false);
          this.reset();
        }, 4000);
      }
    }

  // Für den "zurück" Button
  back() {
    const prevIndex = this.index() - 1;

    if (prevIndex >= 0) {
      this.index.set(prevIndex);
      this.currentTask.set(this.daten.tasks[prevIndex]);
    }
  }

  // Resettet Aufgabentyp nach Abschluss
  reset(){
    this.index.set(0);
    this.currentTask.set(this.daten.tasks[0]);
    this.maxIndex = 0;
  }
}
