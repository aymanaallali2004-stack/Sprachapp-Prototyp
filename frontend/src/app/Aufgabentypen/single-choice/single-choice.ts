import {Component, Input, Output, EventEmitter, inject,} from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import {ExerciseService} from '../exercise-service';
import {AuthService} from '../../auth/auth.service';
import {BeginnerCourseService} from '../../beginnerCourse/beginner-course.service';
import {CheckSingleChoiceDTO} from '../../interfaces/CheckSingleChoiceDTO';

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
  allSolutions: string[] = [];
  selectedAnswer: string | null = null;
  filledBars: number = Math.floor(Math.random() * 5) + 1; // developer.mozilla.org/de/docs/Web/JavaScript/Reference/Global_Objects/Math/random


  snackbarVisible = false;

  @Input()
  set data(d: any) {
    if (!d || d === " ") return;

    this.task = d.question;
    this.correctAnswer = d.answer;
    this.allSolutions = d.allSolutions;

    const currentIndex = this.aufgabenService.index();
    const savedAnswers = this.aufgabenService.clicked();
    const savedValue = savedAnswers[currentIndex];

    if (typeof savedValue === 'string' && savedValue.trim() !== '') {
      this.selectedAnswer = savedValue;
    } else {
      this.selectedAnswer = null;
    }
  }

  saveProgress() {
    const currentIndex = this.aufgabenService.index();
    const currentClicked = [...this.aufgabenService.clicked()];

    while (currentClicked.length <= currentIndex) {
      currentClicked.push('');
    }

    currentClicked[currentIndex] = this.selectedAnswer ?? '';
    this.aufgabenService.clicked.set(currentClicked);
    this.aufgabenService.saveGameState();
  }

  checkSolution() {
    const task = this.aufgabenService.currentTask();
    if (!this.selectedAnswer || !task || !this.userId) return;

    // SÄUBERUNG: Wir stellen sicher, dass JEDES Element im clicked-Array ein String ist
    const cleanedClicked = this.aufgabenService.clicked().map(item => {
      if (typeof item === 'string') return item;
      return "";
    });

    const answerDTO: CheckSingleChoiceDTO = {
      userId: Number(this.userId),
      vocabularyId: Number(task.vocabularyId),
      exerciseId: Number(task.exerciseId),
      selectedAnswer: String(this.selectedAnswer),
      index: Number(this.aufgabenService.index()),
      clicked: cleanedClicked // Hier das gesäuberte Array nutzen
    };

    this.exerciseService.checkSingleChoiceAnswer(answerDTO).subscribe({
      next: (response: any) => {
        if (response && response.check) {
          this.correct.emit();
          // Wenn Backend sagt is true, dann wird der IsCorrect-Array geupdated an der Stelle am Index.
          if(response.check === true) {
            this.aufgabenService.updateIsCorrectArray();
          }
          else {
            return;
          }
        } else {
          this.snackbarVisible = true;
          setTimeout(() => this.snackbarVisible = false, 2000);
        }
        this.saveProgress();
      },
      error: (err) => console.error('Fehler bei der Prüfung:' + JSON.stringify(answerDTO), err)
    });
  }
}
