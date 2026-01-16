import {Component, Input, Output, EventEmitter } from '@angular/core';
import {CommonModule} from '@angular/common';
import {FormsModule} from '@angular/forms';

@Component({
  selector: 'app-multiple-choice',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './multiple-choice.html',
  styleUrl: './multiple-choice.css'
})


export class MultipleChoice {
  @Output() correct = new EventEmitter<void>(); // Emitted Signal, wenn Antwort richtig sein sollte

  task = '';
  askIfCorrect = '';
  answers: string[] = [];
  falseAnswers: string[] = [];
  allAnswers: string[] = [];
  question = '';

  givenSolution: string[] = [];
  snackbarVisible = false;

  @Input()
  set data(d: any) {
    if (!d) return;

    this.task = d.task;
    this.askIfCorrect = d.askIfCorrect;
    this.answers = d.answers;
    this.falseAnswers = d.falseAnswers;

    this.allAnswers = [...this.answers, ...this.falseAnswers].sort(() => Math.random() - 0.5);
    if(this.askIfCorrect.toLowerCase() == 'true'){this.question = 'Wähle die richtigen Antworten aus!'}
    else{this.question = 'Wähle die falschen Antworten aus!'}
  }

  checkSolution(){
    if (this.givenSolution.length !== this.answers.length) {
          this.showSnackbar()
          return;
    }
    for (let answer of this.answers){
      if(!this.givenSolution.includes(answer)){
          this.showSnackbar();
          return;
        }
      }
      this.givenSolution = [];
      this.correct.emit();
  }

  showSnackbar(){
    this.snackbarVisible = true;
    setTimeout(() => {
      this.snackbarVisible = false;
    }, 2000); // disappear after 2 sec
  }

  toggle(word: string, checked: boolean) {
    if (checked) {
      this.givenSolution.push(word);
    } else {
      this.givenSolution = this.givenSolution.filter(w => w !== word);
    }
  }
}
