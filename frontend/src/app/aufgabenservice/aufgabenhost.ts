import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { AufgabenService } from './aufgabenservice';
import { SingleChoice } from '../Aufgabentypen/single-choice/single-choice';
import { Satzbau } from '../Aufgabentypen/satzbau/satzbau';
import { Freitext } from '../Aufgabentypen/freitext/freitext';

@Component({
  selector: 'app-aufgaben-host',
  standalone: true,
  imports: [CommonModule, SingleChoice, Satzbau, Freitext],
  templateUrl: './aufgabenhost.html'
})
export class AufgabenHostComponent {
  constructor(public service: AufgabenService) {}

  onCorrect() {
    this.service.next();
  }

  calculateProgress(): number {
    return ((this.service.index()) / this.service['daten'].tasks.length * 100);
  }
}

