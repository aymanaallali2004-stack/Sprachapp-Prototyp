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

  wort: any;
  fragen: {de: string, fr: string} [] = [];
  optionen:  {de: string, fr: string} [] [] = [];
  ausgewaehlt: string [] [] = [];
  Fortschritt: number = 70 // Nur erstmal für das viuelle,
                            // muss mir eine Lösung überlegen wie ich den Fortschritt dynamissch an die Aufgaben
                            // anbinden kann.
  istKorrekt :boolean [] = [];
  istFalsch: boolean [] = [];
  ergebnis: string [] = [];

  aktuelleFrageIndex: number = 0;
  constructor(private vokabService: VokabularService) {
  }

  ngOnInit() {
    this.fragen = [
      ...this.vokabService.getArray(0),
      ...this.vokabService.getArray(1)
    ];

    this.fragen.forEach((wort, i) => {
      this.optionen[i] = this.vokabService.holeOptionen(wort.fr);
      this.ausgewaehlt[i] = [];
    });
  }

  naechsteFrage() {
    if(this.aktuelleFrageIndex < this.fragen.length-1) {
      this.aktuelleFrageIndex++;
    }
    else {
      alert('Du bist fertig mit der Lektion.')
    }
  }

  frageDavor() {
    if(this.aktuelleFrageIndex > 0) {
      this.aktuelleFrageIndex--;
    }
    else{
      alert('Du bist wieder am Anfang der Übung');
    }
  }

  berechneFortschritt(): number {
    if(!this.fragen || this.fragen.length === 0)
      return 0;
    return ((this.aktuelleFrageIndex)/ this.fragen.length) * 100;
  }

  getProgressContainerWidth(): string {
    const textLength = this.fragen[this.aktuelleFrageIndex].de.length;
    return Math.max(100, textLength * 8) + 'px';
  }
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

  pruefeDieEingabe(richtigeAntwort: string, index: number, dieOptionen : { de: string , fr: string} []) {
   const antwort = this.vokabService.pruefeDieEingabe(richtigeAntwort, index, dieOptionen, this.ausgewaehlt, this.ergebnis);

   if(antwort) {
     this.istKorrekt[index] = true;
     this.istFalsch[index] = false;
   }
   else {
     this.istKorrekt[index] = false;
     this.istFalsch[index] = true;
   }
  }
}
