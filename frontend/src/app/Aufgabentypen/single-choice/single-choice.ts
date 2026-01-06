import { Component, Input, Output, EventEmitter, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';

@Component({
  selector: 'app-single-choice',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './single-choice.html',
  styleUrl: './single-choice.css'
})
/*
  Eine Komponente bei denen User:innen zwischen verschiedenen Auswahlmöglichkeiten eine korrekte Übersetzung auswählen müssen.
  Diese nimmt einen String zuUbersetzen, einen String loesungsWort und ein String Array falscheAntworten entgegen, lässt den User in einem
  Interface, welches an den Duden angelehnt ist, die richtige Antwort auswählen und - wenn korrekt - leitet den User wieder an die nächste Frage zurück.

  Imports: String zuUbersetzen, String loesungsWort, String[] falscheAntworten
*/

export class SingleChoice{

  @Output() correct = new EventEmitter<void>(); // Emitted Signal wenn Antwort richtig sein sollte

  task!: string;
  correctAnswer!: string;
  falseAnswer: string[] = [];

  allSolutions: string[] = [];
  selectedAnswer: string | null = null;
  filledbars: number = Math.floor(Math.random() * 5) + 1; // developer.mozilla.org/de/docs/Web/JavaScript/Reference/Global_Objects/Math/random


  snackbarVisible = false;
  snackbarMessage = '';

  @Input()
  set data(d: any) { // Alle Daten werden vom Backend/Aufgabenservice in die Daten die die Single Choice Komponente benutzen kann umgewandelt
    this.task = d.frage;
    this.correctAnswer = d.antwort;
    this.falseAnswer = d.falscheantworten;

    this.filledbars = Math.floor(Math.random() * 5) + 1; // developer.mozilla.org/de/docs/Web/JavaScript/Reference/Global_Objects/Math/random

    this.selectedAnswer = null;
    this.allSolutions = [
      this.correctAnswer,
      ...this.falseAnswer
    ].sort(() => Math.random() - 0.5);
  }

  checkSolution() {
    if (this.selectedAnswer === this.correctAnswer) {
      this.snackbarMessage = 'Richtig!';
      this.correct.emit();
    } else {
      this.snackbarMessage = 'Falsch!';
    }

    this.snackbarVisible = true;
    setTimeout(() => this.snackbarVisible = false, 2000);
  }
}
