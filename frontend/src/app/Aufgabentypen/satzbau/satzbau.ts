import { Component, Input, Output, EventEmitter, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';

@Component({
  selector: 'app-satzbau',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './satzbau.html',
  styleUrl: './satzbau.css'
})
export class Satzbau {
  @Output() correct = new EventEmitter<void>(); // Emitted Signal wenn Antwort richtig sein sollte

  toTranslate = '';
  solution = '';
  falseAnswers: string[] = [];

  givenSolution: string[] = [];
  selection: string[] = [];

  @Input()
  set data(d: any) {
    if (!d) return;

    this.toTranslate = d.question;
    this.solution = d.answer;
    this.falseAnswers = d.falseAnswers ?? [];

    const words = this.solution.split(' ');
    this.selection = this.shuffle(words);
    this.givenSolution = [];
  }

  shuffle(arr: string[]) {
    return [...arr].sort(() => Math.random() - 0.5);
  }


  private selectedWord: string | null = null;

  snackbarVisible = false;
  snackbarMessage = '';


  backToBottom() {
    if (this.givenSolution.length === 0) return;

    this.selection.push(...this.givenSolution);
    this.givenSolution = [];
  }

  checkSolution() {
    const builtSentence = this.givenSolution.join(' ').trim();
    if (builtSentence == this.solution) {
      this.snackbarMessage = "Richtig!"
      this.correct.emit();
    } else {
      this.snackbarMessage = "Falsch!"
    }
    this.snackbarVisible = true;
    setTimeout(() => {
      this.snackbarVisible = false;
    }, 2000); // disappear after 2 sec
  }

  onDragStart(event: DragEvent, wort: string) {
    this.selectedWord = wort;
  }

  allowDrop(event: DragEvent) {
    event.preventDefault(); // nötig für Drop
  }

  onDrop(event: DragEvent, ziel: 'selection' | 'givenSolution') {
    event.preventDefault();

    if (!this.selectedWord) return;

    // Wort aus beiden Listen entfernen (damit du es verschieben kannst)
    this.selection = this.selection.filter(w => w !== this.selectedWord);
    this.givenSolution = this.givenSolution.filter(w => w !== this.selectedWord);

    // Wort der richtigen Liste hinzufügen
    if (ziel === 'selection') {
      this.selection.push(this.selectedWord);
    } else {
      this.givenSolution.push(this.selectedWord);
    }
    this.selectedWord = null;
  }

  shuffleAuswahl() {
    this.selection = [...this.selection].sort(() => Math.random() - 0.5);
  }
}



