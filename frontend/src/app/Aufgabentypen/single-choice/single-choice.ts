import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';

@Component({
  selector: 'app-single-choice',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './single-choice.html',
  styleUrl: './single-choice.css'
})
export class SingleChoice {
  // TODO: Mit Backend ersetzen

  zuUbersetzen = "Money, The";
  loesungsWort = "Geld";
  falscheAntworten = ["Grün", "Blau", "Haare", "Vielleicht"];
  alleAntworten: string[] = [this.loesungsWort, ...this.falscheAntworten].sort(() => Math.random() - 0.5);
  selectedAntwort: string | null = null;
  filledbars: number = Math.floor(Math.random() * 5) + 1; // developer.mozilla.org/de/docs/Web/JavaScript/Reference/Global_Objects/Math/random


  snackbarVisible = false;
  snackbarMessage = '';


  checkLoesung() {
    if (this.selectedAntwort === this.loesungsWort) {
      this.snackbarMessage = 'Richtig!';
    } else {
      this.snackbarMessage = 'Falsch!';
    }

    this.snackbarVisible = true;
    setTimeout(() => this.snackbarVisible = false, 2000);
  }
}
