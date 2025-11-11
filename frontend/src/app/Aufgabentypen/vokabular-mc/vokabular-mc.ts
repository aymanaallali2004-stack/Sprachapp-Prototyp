import {Component, OnInit} from '@angular/core';
import {VokabularService} from '../vok-service/vokabular';

@Component({
  selector: 'app-vokabular-mc',
  templateUrl: './vokabular-mc.html',
  standalone: true,
  imports: [],
  styleUrl: './vokabular-mc.css'
})
export class VokabularMc implements OnInit{

  wort: any;
  fragen: {de: string, fr: string} [] = [];
  optionen:  {de: string, fr: string} [] [] = [];
  ausgewählt: string [] [] = [];
  Fortschritt: number = 70 // Nur erstmal für das viuelle,
                            // muss mir eine Lösung überlegen wie ich den Fortschritt dynamissch an die Aufgaben
                            // anbinden kann.
  ergebnis: string [] = [];
  constructor(private vokabService: VokabularService) {
  }

  ngOnInit() {
    this.fragen = [
      ...this.vokabService.getArray(0),
      ...this.vokabService.getArray(1)
    ];

    this.fragen.forEach((wort, i) => {
      this.optionen[i] = this.vokabService.holeOptionen(wort.fr);
      this.ausgewählt[i] = [];
    });
  }

  toggleAuswahl(option: string, index: number, event: any) {
    if(!this.ausgewählt[index]) {
      this.ausgewählt[index] = [];
    }
    if (event.target.checked) {
      this.ausgewählt[index].push(option);
    } else {
      this.ausgewählt[index] = this.ausgewählt[index].filter(a => a !== option);
    }
  }

  pruefeDieEingabe(richtigeAntwort: string, index: number, dieOptionen : { de: string , fr: string} []) {
   this.vokabService.pruefeDieEingabe(richtigeAntwort, index, dieOptionen, this.ausgewählt, this.ergebnis);

  }

  berechneFortschritt(wort: string): number {
    let count: number = 0;
    let gesamteLaenge = this.vokabService.getAllArray().flat().length;
    for(let i = 0; i < gesamteLaenge; i++) {
      if(true) {
        count++;
      }
    }
    let derFortschritt = (count/gesamteLaenge) * 100;
    return derFortschritt;
  }

}
