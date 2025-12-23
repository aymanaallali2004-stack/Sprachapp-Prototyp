import {Component} from '@angular/core';
import {CommonModule} from '@angular/common';
import {RouterLink} from '@angular/router';

@Component({
  selector: 'app-single-choice',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './single-choice.html',
  styleUrl: './single-choice.css'
})
export class SingleChoice {
  // TODO: Mit Backend ersetzen

  zuUbersetzen = "Blau, das";
  loesungsWort = "Blau";
  falscheAntworten = ["Grün", "Geld", "Haare"];
  alleAntworten: string[] = [this.loesungsWort, ...this.falscheAntworten].sort(() => Math.random() - 0.5);

  checkLoesung(){

}
}
