import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { AufgabenService } from './aufgabenservice';
import { SingleChoice } from '../Aufgabentypen/single-choice/single-choice';
import { Satzbau } from '../Aufgabentypen/satzbau/satzbau';

@Component({
  selector: 'app-aufgaben-host',
  standalone: true,
  imports: [CommonModule, SingleChoice, Satzbau],
  templateUrl: './aufgabenhost.html'
})
export class AufgabenHostComponent {
  constructor(public service: AufgabenService) {}

  onCorrect() {
    this.service.next();
  }
}

