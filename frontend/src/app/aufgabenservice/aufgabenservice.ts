import { Injectable, signal } from '@angular/core';
import { Router } from '@angular/router';

@Injectable({ providedIn: 'root' })
export class AufgabenService {
  
  // TODO: Später mit Backend Daten ersetzen
  private daten = {
    kursId: 'EN_anfaenger',
    tasks: [
      {
        eType: 'SC',
        question: 'Good morning',
        answer: 'Guten Morgen',
        falseAnswers: ['Gute Nacht', 'Guten Abend']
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
  };

  constructor(private router: Router) {}

  index = signal(0);
  currentTask = signal(this.daten.tasks[0]);

  next() {
    // TODO: Vokabel in gelernte Vokabeln Liste einfügen
    const nextIndex = this.index()+1;
    if (nextIndex < this.daten.tasks.length) { // Solange Übungen noch vorhanden werden die einzelnen Übungen abgerufen
      this.index.set(nextIndex);
      this.currentTask.set(this.daten.tasks[nextIndex]);
    } else {
      this.router.navigate(['/lektionsauswahl']); // Wenn fertig zurück zur Lektionswahl
      this.reset()
    }
  }

  reset(){
    this.index.set(0);
    this.currentTask.set(this.daten.tasks[0]);
  }
}
