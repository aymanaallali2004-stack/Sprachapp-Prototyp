import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { AufgabenService } from './aufgabenservice';
import { SingleChoice } from '../Aufgabentypen/single-choice/single-choice';
import { Satzbau } from '../Aufgabentypen/satzbau/satzbau';
import { Freitext } from '../Aufgabentypen/freitext/freitext';
import {MultipleChoice} from '../Aufgabentypen/multiple-choice/multiple-choice';

@Component({
  selector: 'app-aufgaben-host',
  standalone: true,
  imports: [CommonModule, SingleChoice, Satzbau, Freitext, MultipleChoice],
  templateUrl: './aufgabenhost.html'
})
export class AufgabenHostComponent {
  constructor(public service: AufgabenService) {}
  snackbarVisible = false;

  // Wenn korrekt, Service aufrufen
  onCorrect() {
    this.service.next();
    this.snackbarVisible = true;
    setTimeout(() => {
      this.snackbarVisible = false;
    }, 2000); // disappear after 2 sec
  }

  onBackwards(){
    this.service.back();
  }

  onForwards(){
    const nextIndex = this.service.index() +1;
    if (nextIndex <= this.service.maxIndex){
      this.service.next();
    }
  }

  // Progess für Progress Bar
  calculateProgress(): number {
    return Math.floor((this.service.index()) / this.service['daten'].tasks.length * 100);
  }

  calculateMax(): number {
    return Math.floor((this.service.maxIndex) / this.service['daten'].tasks.length * 100);
  }
}

