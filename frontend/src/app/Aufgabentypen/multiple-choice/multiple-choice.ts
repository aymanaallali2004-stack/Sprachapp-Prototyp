import {Component, Input, Output, EventEmitter } from '@angular/core';
import {CommonModule} from '@angular/common';
import {FormsModule} from '@angular/forms';

@Component({
  selector: 'app-multiple-choice',
  imports: [CommonModule, FormsModule],
  templateUrl: './multiple-choice.html',
  styleUrl: './multiple-choice.css'
})
export class MultipleChoice {
  @Output() correct = new EventEmitter<void>(); // Emitted Signal wenn Antwort richtig sein sollte

  task: String | undefined;
  askIfCorrect: boolean | undefined;
  answers: string[] = [];
  falseAnswers: string[] = [];

  givenSolution: string[] = [];

  @Input()
  set data(d: any) {
    if (!d) return;

    this.task = d.task;
    this.askIfCorrect = d.askIfCorrect;
    this.answers = d.answer;
    this.falseAnswers = d.falseAnswers;

    // const words = this.solution.split(' ');
   // this.selection = this.shuffle(words);
   // this.givenSolution = [];
  }


}
