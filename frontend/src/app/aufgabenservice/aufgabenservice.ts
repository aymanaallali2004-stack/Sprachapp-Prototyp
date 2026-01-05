import { Injectable, signal } from '@angular/core';
import { Router } from '@angular/router';

@Injectable({ providedIn: 'root' })
export class AufgabenService {
  // TODO: Später mit Backend Daten ersetzen
  private daten = {
    kursId: 'EN_anfaenger',
    aufgaben: [
      {
        aufgabentyp: 'SC',
        frage: 'Good morning',
        antwort: 'Guten Morgen',
        falscheantworten: ['Gute Nacht', 'Guten Abend']
      },
      {
        aufgabentyp: 'SC',
        frage: 'Money',
        antwort: 'Geld',
        falscheantworten: ['Haben', 'Blau Machen', 'Sein']
      },
      {
        aufgabentyp: 'SC',
        frage: 'Hallo',
        antwort: 'Hello',
        falscheantworten: ['Haben', 'Blau Machen', 'Sein']
      },
      {
        aufgabentyp: 'SC',
        frage: 'Yes',
        antwort: 'Ja',
        falscheantworten: ['Haben', 'Blau Machen', 'Sein']
      }
    ]
  };

  constructor(private router: Router) {}

  index = signal(0);
  aktuelleAufgabe = signal(this.daten.aufgaben[0]);

  next() {
    // TODO: Vokabel in gelernte Vokabeln Liste einfügen
    const nextIndex = this.index()+1;
    if (nextIndex < this.daten.aufgaben.length) { // Solange Übungen noch vorhanden werden die einzelnen Übungen abgerufen
      this.index.set(nextIndex);
      this.aktuelleAufgabe.set(this.daten.aufgaben[nextIndex]);
    } else {
      this.router.navigate(['/lektionsauswahl']); // Wenn fertig zurück zur Lektionswahl
      this.reset()
    }
  }

  reset(){
    this.index.set(0);
    this.aktuelleAufgabe.set(this.daten.aufgaben[0]);
  }
}
