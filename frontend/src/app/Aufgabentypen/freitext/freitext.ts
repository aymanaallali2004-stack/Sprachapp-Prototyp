import { Component, Input, Output, EventEmitter, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';

@Component({
  selector: 'app-freitext',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './freitext.html',
  styleUrl: './freitext.css'
})
export class Freitext {
  @Output() correct = new EventEmitter<void>(); // Emitted Signal wenn Antwort richtig sein sollte

  toTranslate = '';
  solution = '';
  hint = '';
  givenSolution = '';
  tries = 0;

  @Input()
  set data(d: any) {
    if (!d) return;

    this.toTranslate = d.question;
    this.solution = d.answer;
    this.hint = d.hint ?? [];
  }


  private selectedWord: string | null = null;

  snackbarVisible = false;
  snackbarMessage = '';


  checkSolution() {
    if (this.givenSolution == this.solution) {
      this.snackbarMessage = "Richtig!"
      this.correct.emit();
    } else {
      this.tries++;
      this.snackbarMessage = "Falsch!"
    }
    this.snackbarVisible = true;
    setTimeout(() => {
      this.snackbarVisible = false;
    }, 2000); // disappear after 2 sec
  }
}



