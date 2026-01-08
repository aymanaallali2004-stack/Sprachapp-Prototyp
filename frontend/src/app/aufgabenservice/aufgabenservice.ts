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
      },

      // -------- more tasks --------

      {
        eType: 'Freitext',
        question: 'House',
        answer: 'Haus',
        hint: 'H-s'
      },
      {
        eType: 'SC',
        question: 'Dog',
        answer: 'Hund',
        falseAnswers: ['Katze', 'Vogel', 'Fisch']
      },
      {
        eType: 'SC',
        question: 'Good morning',
        answer: 'Guten Morgen',
        falseAnswers: ['Gute Nacht', 'Hallo', 'Tschüss']
      },
      {
        eType: 'Freitext',
        question: 'Book',
        answer: 'Buch',
        hint: 'B-ch'
      },
      {
        eType: 'SC',
        question: 'Thank you',
        answer: 'Danke',
        falseAnswers: ['Bitte', 'Hallo', 'Tschüss']
      },
      {
        eType: 'Satzbau',
        question: 'Ich lerne Deutsch',
        answer: 'I am learning German',
        falseAnswers: 'I Learn German German Learn I Learning'
      },
      {
        eType: 'Freitext',
        question: 'Water',
        answer: 'Wasser',
        hint: 'W-ss-r'
      },
      {
        eType: 'SC',
        question: 'Cat',
        answer: 'Katze',
        falseAnswers: ['Hund', 'Maus', 'Vogel']
      },
      {
        eType: 'Satzbau',
        question: 'Wir gehen nach Hause',
        answer: 'We are going home',
        falseAnswers: 'We Go Home Going Home'
      }
    ]
  }

  constructor(private router: Router) {}

  index = signal(0);
  currentTask = signal(this.daten.tasks[0]);
  taskCount = this.daten.tasks.length

  next() {
    // TODO: Vokabel in gelernte Vokabeln Liste einfügen
    const nextIndex = this.index()+1;
    if (nextIndex < this.taskCount) { // Solange Übungen noch vorhanden werden die einzelnen Übungen abgerufen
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
