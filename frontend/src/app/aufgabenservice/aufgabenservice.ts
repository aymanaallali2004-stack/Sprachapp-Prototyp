import { Injectable, signal } from '@angular/core';
import { Router } from '@angular/router';

@Injectable({ providedIn: 'root' })
export class AufgabenService {

  // TODO: Später mit Backend Daten ersetzen
  private daten = {
    kursId: 'EN_anfaenger',
    tasks: [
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
        falseAnswers: 'Yes Dislike Actually True'
      }
    ]
  }

  constructor(private router: Router) {}

  index = signal(0);
  currentTask = signal(this.daten.tasks[0]);
  taskCount = this.daten.tasks.length
  alreadyCompleted = signal(false);

  next() {
    // TODO: Vokabel in gelernte Vokabeln Liste einfügen
    const nextIndex = this.index()+1;
    if (nextIndex < this.taskCount) { // Solange Übungen noch vorhanden werden die einzelnen Übungen abgerufen
      this.index.set(nextIndex);
      this.currentTask.set(this.daten.tasks[nextIndex]);
    } else {
      this.alreadyCompleted.set(true);

      setTimeout(() => {
        this.router.navigate(['/lektionsauswahl']);
        this.reset();
        this.alreadyCompleted.set(false);
      }, 4000);
    }
  }

  reset(){
    this.index.set(0);
    this.currentTask.set(this.daten.tasks[0]);
  }
}
