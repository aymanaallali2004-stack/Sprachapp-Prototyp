import { Injectable, signal } from '@angular/core';
import { Router } from '@angular/router';

@Injectable({ providedIn: 'root' })
export class AufgabenService {

  private freitext_daten = {
    kursId: 'Freitext_Kurs',
    tasks: [
      { eType: 'Freitext', question: 'Money', answer: 'Geld', hint: 'G-l-' },
      { eType: 'Freitext', question: 'Widerrufen', answer: 'Revoke', hint: 'Re--ke' },
      { eType: 'Freitext', question: 'Spaß', answer: 'Fun', hint: 'F-n' },
      { eType: 'Freitext', question: 'Haus', answer: 'House', hint: 'Ho-se' },
      { eType: 'Freitext', question: 'Auto', answer: 'Car', hint: 'C-r' },
      { eType: 'Freitext', question: 'Freund', answer: 'Friend', hint: 'Fr--nd' },
      { eType: 'Freitext', question: 'Lernen', answer: 'Learn', hint: 'Le--n' },
      { eType: 'Freitext', question: 'Buch', answer: 'Book', hint: 'B--k' },
      { eType: 'Freitext', question: 'Arbeiten', answer: 'Work', hint: 'Wo--' },
      { eType: 'Freitext', question: 'Zeit', answer: 'Time', hint: 'Ti--' },
      { eType: 'Freitext', question: 'Essen', answer: 'Food', hint: 'Fo--' },
      { eType: 'Freitext', question: 'Trinken', answer: 'Drink', hint: 'Dr--k' }
    ]
  };

  private mc_daten = {
    kursId: 'mc_Kurs',
    tasks: [
      { eType: 'MC', askIfCorrect: 'true', task: 'Was heißt "Match"?', answers: ['Streichholz', 'Spiel', 'Gegner'], falseAnswers: ['Krankenwagen', 'Blau', 'Hören', 'Dabei', 'Durchschnitt'] },
      { eType: 'MC', askIfCorrect: 'false', task: 'Welche Übersetzungen für "House" sind falsch?', answers: ['Maus', 'Auto'], falseAnswers: ['Haus', 'Gebäude'] },
      { eType: 'MC', askIfCorrect: 'true', task: 'Was heißt "Car"?', answers: ['Auto', 'Wagen'], falseAnswers: ['Baum', 'Buch'] },
      { eType: 'MC', askIfCorrect: 'false', task: 'Welche Übersetzungen für "Book" sind falsch?', answers: ['Stuhl', 'Tisch'], falseAnswers: ['Buch', 'Heft'] },
      { eType: 'MC', askIfCorrect: 'true', task: 'Was heißt "Friend"?', answers: ['Freund', 'Kumpel'], falseAnswers: ['Feind', 'Lehrer'] },
      { eType: 'MC', askIfCorrect: 'false', task: 'Welche Übersetzungen für "Dog" sind falsch?', answers: ['Katze', 'Vogel'], falseAnswers: ['Hund', 'Hündchen'] }
    ]
  };

  private daten: any = this.freitext_daten;

  constructor(private router: Router) {
    this.router.events.subscribe(() => {
      const aufgabentyp =
        this.router.parseUrl(this.router.url).queryParams['aufgabentyp'];

      switch (aufgabentyp) {
        case 'MC':
          this.daten = this.mc_daten;
          break;

        case 'Freitext':
          this.daten = this.freitext_daten;
          break;

        default:
          return;
      }

      this.index.set(0);
      this.currentTask.set(this.daten.tasks[0]);
      this.taskCount = this.daten.tasks.length;
      this.completed.set(false);
    });
  }

  index = signal(0);
  currentTask = signal(this.daten.tasks[0]);
  taskCount = this.daten.tasks.length;
  completed = signal(false);
  maxIndex = 0;

  next() {
    const nextIndex = this.index() + 1;

    if (nextIndex < this.taskCount) {
      if (nextIndex > this.maxIndex) {
        this.maxIndex = nextIndex;
      }
      this.index.set(nextIndex);
      this.currentTask.set(this.daten.tasks[nextIndex]);
    } else {
      this.completed.set(true);
      this.index.set(this.index() + 1);

      setTimeout(() => {
        this.router.navigate(['/lektionsauswahl']);
        this.completed.set(false);
        this.reset();
      }, 4000);
    }
  }

  back() {
    const prevIndex = this.index() - 1;

    if (prevIndex >= 0) {
      this.index.set(prevIndex);
      this.currentTask.set(this.daten.tasks[prevIndex]);
    }
  }

  reset() {
    this.index.set(0);
    this.currentTask.set(this.daten.tasks[0]);
  }
}
