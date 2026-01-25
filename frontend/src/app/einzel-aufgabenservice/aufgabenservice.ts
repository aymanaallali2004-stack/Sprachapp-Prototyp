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

  private satzbau_daten = {
    kursId: 'Satzbau_Kurs',
    tasks: [
      { eType: 'Satzbau', question: 'I am happy', answer: 'Ich bin glücklich', hint: '' },
      { eType: 'Satzbau', question: 'The house is big', answer: 'Das Haus ist groß', hint: '' },
      { eType: 'Satzbau', question: 'We learn German', answer: 'Wir lernen Deutsch', hint: '' },
      { eType: 'Satzbau', question: 'He plays football', answer: 'Er spielt Fußball', hint: '' },
      { eType: 'Satzbau', question: 'She drinks water', answer: 'Sie trinkt Wasser', hint: '' }
    ]
  };

  private freitext_daten_fr = {
    kursId: 'Freitext_Kurs_Fr',
    tasks: [
      { eType: 'Freitext', question: 'Argent', answer: 'Geld', hint: 'G-l-' },
      { eType: 'Freitext', question: 'Révoquer', answer: 'Revoke', hint: 'Re--ke' },
      { eType: 'Freitext', question: 'Plaisir', answer: 'Fun', hint: 'F-n' },
      { eType: 'Freitext', question: 'Maison', answer: 'House', hint: 'Ho-se' },
      { eType: 'Freitext', question: 'Voiture', answer: 'Car', hint: 'C-r' },
      { eType: 'Freitext', question: 'Ami', answer: 'Friend', hint: 'Fr--nd' },
      { eType: 'Freitext', question: 'Apprendre', answer: 'Learn', hint: 'Le--n' },
      { eType: 'Freitext', question: 'Livre', answer: 'Book', hint: 'B--k' },
      { eType: 'Freitext', question: 'Travailler', answer: 'Work', hint: 'Wo--' },
      { eType: 'Freitext', question: 'Temps', answer: 'Time', hint: 'Ti--' },
      { eType: 'Freitext', question: 'Manger', answer: 'Food', hint: 'Fo--' },
      { eType: 'Freitext', question: 'Boire', answer: 'Drink', hint: 'Dr--k' }
    ]
  };

  private mc_daten_fr = {
    kursId: 'mc_Kurs_Fr',
    tasks: [
      { eType: 'MC', askIfCorrect: 'true', task: 'Que veut dire "Maison"?', answers: ['Haus', 'Heim'], falseAnswers: ['Maus', 'Schule'] },
      { eType: 'MC', askIfCorrect: 'false', task: 'Quelles traductions pour "Chien" sont fausses?', answers: ['Katze', 'Vogel'], falseAnswers: ['Hund', 'Hündchen'] },
      { eType: 'MC', askIfCorrect: 'true', task: 'Que veut dire "Voiture"?', answers: ['Auto', 'Wagen'], falseAnswers: ['Fahrrad', 'Buch'] },
      { eType: 'MC', askIfCorrect: 'true', task: 'Que veut dire "Livre"?', answers: ['Buch', 'Heft'], falseAnswers: ['Tisch', 'Stuhl'] }
    ]
  };

  private satzbau_daten_fr = {
    kursId: 'Satzbau_Kurs_Fr',
    tasks: [
      { eType: 'Satzbau', question: 'Je suis heureux', answer: 'Ich bin glücklich', hint: '' },
      { eType: 'Satzbau', question: 'La maison est grande', answer: 'Das Haus ist groß', hint: '' },
      { eType: 'Satzbau', question: 'Nous apprenons l\'allemand', answer: 'Wir lernen Deutsch', hint: '' },
      { eType: 'Satzbau', question: 'Il joue au football', answer: 'Er spielt Fußball', hint: '' },
      { eType: 'Satzbau', question: 'Elle boit de l\'eau', answer: 'Sie trinkt Wasser', hint: '' }
    ]
  };

  private daten: any = this.freitext_daten;

  constructor(private router: Router) {
    this.router.events.subscribe(() => {
      const url = this.router.url;
      const isFrench = url.includes('fr-') || localStorage.getItem('selectedLanguage') === 'French';

      const aufgabentyp =
        this.router.parseUrl(this.router.url).queryParams['aufgabentyp'];

      switch (aufgabentyp) {
        case 'MC':
          this.daten = isFrench ? this.mc_daten_fr : this.mc_daten;
          break;

        case 'Freitext':
          this.daten = isFrench ? this.freitext_daten_fr : this.freitext_daten;
          break;

        case 'Satzbau':
          this.daten = isFrench ? this.satzbau_daten_fr : this.satzbau_daten;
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
