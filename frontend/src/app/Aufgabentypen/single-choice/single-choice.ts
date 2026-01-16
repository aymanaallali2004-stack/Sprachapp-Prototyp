import {Component, Input, Output, EventEmitter, inject,} from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import {ExerciseService} from '../exercise-service';
import {AuthService} from '../../auth/auth.service';
import {BeginnerCourseService} from '../../beginnerCourse/beginner-course.service';
import {SingleChoiceAnswerDTO} from '../../interfaces/SingleChoiceAnswerDTO';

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

  private exerciseService= inject(ExerciseService);
  private  authService = inject(AuthService);
  private aufgabenService = inject(BeginnerCourseService);


  userId = this.authService.getUserId();

  @Output() correct = new EventEmitter<void>(); // Emitted Signal wenn Antwort richtig sein sollte

  task!: string;
  correctAnswer!: string;
  falseAnswer: string[] = [];

  allSolutions: string[] = [];
  selectedAnswer: string | null = null;
  filledbars: number = Math.floor(Math.random() * 5) + 1; // developer.mozilla.org/de/docs/Web/JavaScript/Reference/Global_Objects/Math/random


  snackbarVisible = false;

  @Input()
  set data(d: any) { // Alle Daten werden vom Backend/Aufgabenservice in die Daten die, die Single Choice Komponente benutzen kann umgewandelt
    this.task = d.question;
    this.correctAnswer = d.answer;
    this.falseAnswer = d.falseAnswers;

    this.filledbars = Math.floor(Math.random() * 5) + 1; // developer.mozilla.org/de/docs/Web/JavaScript/Reference/Global_Objects/Math/random

    this.selectedAnswer = null;
    this.allSolutions = [
      this.correctAnswer,
      ...this.falseAnswer
    ].sort(() => Math.random() - 0.5);
  }

  checkSolution() {
    const task = this.aufgabenService.currentTask();

    // Sicherheitscheck: Nur weitermachen, wenn alles da ist
    if (!this.selectedAnswer || !task || !this.userId) return;

    // Erstelle ein Objekt, das exakt dem Interface entspricht
    const answerDTO: SingleChoiceAnswerDTO = {
      userId: Number(this.userId),
      vocabularyId: Number(task.vocabularyId),
      exerciseId: Number(task.exerciseId),
      selectedAnswer: this.selectedAnswer, // Deine Variable aus der Komponente!
    };

    this.exerciseService.checkSingleChoiceAnswer(answerDTO).subscribe({
      next: (response: any) => {
        if (response && response.check) {
          this.correct.emit();
        } else {
          this.snackbarVisible = true;
          setTimeout(() => this.snackbarVisible = false, 2000);
        }
      },
      error: (err) => console.error('Fehler bei der Prüfung:', err)
    });
  }
}
