import {Component, OnInit} from '@angular/core';
import {CommonModule} from '@angular/common';
import {VokabularService} from '../vok-service/vokabular';

@Component({
  selector: 'app-vokabular-mc',
  templateUrl: './vokabular-mc.html',
  standalone: true,
  imports: [CommonModule],
  styleUrl: './vokabular-mc.css'
})
export class VokabularMc implements OnInit{

  fragen: {de: string, fr: string} [] = [];  // Array mit allen möglichen Fragen/Vokabeln
  optionen:  {de: string, fr: string} [] [] = [];  // Array mit allen möglichen Antworten
  ausgewaehlt: string [] [] = [];  // array das ausgewählte Antworten managt
  istKorrekt :boolean [] = [];  //speichert an der Stelle im Laufe des Programms, ob es richtig ist an der Stelle Index
  istFalsch: boolean [] = [];  //speichert an der Stelle im Laufe des Programms, ob es falsch ist an der Stelle Index
  ergebnis: string [] = [];  //Für das Feedback
  abgeschlossene: boolean [] = [];  // Array für das Markieren von Fragen, es verhält sich in Methoden synchron wegen Index.
  aktuelleFrageIndex: number = 0;  // Ein Index der das aktuelle Wort darstellt
  antwortGeprueft = false;  //Variabel die überprüft, ob Antwort geprüft worden ist

  //Aufruf von der Service-Komponente
  constructor(private vokabService: VokabularService) {
  }

  // Initialisierung der Multiple-Choice-Aufgabe bzw. der Fragen und Antwortmöglichkeiten
  ngOnInit() {
    this.fragen = [
      ...this.vokabService.getArray(0),
      ...this.vokabService.getArray(1)
    ];
    this.fragen.forEach((wort, i) => {
      this.optionen[i] = this.vokabService.holeOptionen(wort.fr);
      this.ausgewaehlt[i] = [];
      this.abgeschlossene[i]=false;
    });
  }

  berechneFortschritt(): number { // Diese Methode berechnet den Fortschritt, aber anhand der Aufgaben nicht, ob sie richtig sind.
    if(!this.fragen || this.fragen.length === 0)
      return 0;
    return ((this.aktuelleFrageIndex + 1)/ this.fragen.length) * 100;
  }

  /**
   * Toggle-Auswahl für eine Multiple-Choice-Frage.
   *
   *   Wird aufgerufen, wenn eine Checkbox angeklickt wird.
   *   Fügt die Option zum Array `ausgewaehlt[index]` hinzu,
   *   wenn sie aktiviert wird.
   *   Entfernt die Option wieder aus `ausgewaehlt[index]`,
   *   wenn sie deaktiviert wird.
   *   Stellt sicher, dass das Array für die Frage existiert,
   *   bevor Elemente hinzugefügt oder entfernt werden.
   */
  toggleAuswahl(option: string, index: number, event: any) {
    if(!this.ausgewaehlt[index]) {
      this.ausgewaehlt[index] = [];
    }
    if (event.target.checked) {
      this.ausgewaehlt[index].push(option);
    } else {
      this.ausgewaehlt[index] = this.ausgewaehlt[index].filter(a => a !== option);
    }
  }

  /*
  * Diese Methode prüft die Eingabe, die sie als Parameter entgegennimmt, dabei ruft sie den Service auf, die
  * die eigentliche Logik implementiert.*/
  pruefeDieEingabe(richtigeAntwort: string, index: number, dieOptionen : { de: string , fr: string} []) {
   const antwort =
     this.vokabService.
   pruefeDieEingabe(richtigeAntwort, index, dieOptionen, this.ausgewaehlt, this.ergebnis);

   if(antwort) {
     this.istKorrekt[index] = true;
     this.istFalsch[index] = false;
   }
   else {
     this.istKorrekt[index] = false;
     this.istFalsch[index] = true;
   }
   this.antwortGeprueft = true;
  }

  frageDavor() {
    let vorherigerIndex = this.aktuelleFrageIndex-1;

    while(vorherigerIndex >= 0 && this.abgeschlossene[vorherigerIndex]) {
      vorherigerIndex--;
    }
    if(vorherigerIndex >= 0) {
      this.aktuelleFrageIndex = vorherigerIndex;
      this.antwortGeprueft = false;
    }
  }

  naechsteFrage() {
    if(this.istKorrekt[this.aktuelleFrageIndex]) {
      this.abgeschlossene[this.aktuelleFrageIndex] = true;
    }

    let naechsterIndex = this.aktuelleFrageIndex+1;

    while(naechsterIndex < this.fragen.length && this.abgeschlossene[naechsterIndex]) {
      naechsterIndex++;
    }
    if(naechsterIndex < this.fragen.length) {
      this.aktuelleFrageIndex = naechsterIndex;
      this.antwortGeprueft = false;
    }
    else {
      console.log("Alle Fragen wurden abgeschlossen!")
    }
  }

}
