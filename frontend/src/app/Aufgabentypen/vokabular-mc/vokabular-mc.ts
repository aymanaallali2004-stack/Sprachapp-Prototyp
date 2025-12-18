import {Component, OnInit} from '@angular/core';
import {CommonModule} from '@angular/common';
import {VokabularService} from '../vok-service/vokabular';
import {RouterLink} from '@angular/router';
import {CheckMultipleChoiceDTO} from '../../interfaces/CheckMultipleChoiceDTO';
import {VocabularyDTO} from '../../interfaces/VocabularyDTO';
import {forkJoin} from 'rxjs';
import {switchMap,map} from 'rxjs';

@Component({
  selector: 'app-vokabular-mc',
  templateUrl: './vokabular-mc.html',
  standalone: true,
  imports: [CommonModule, RouterLink],
  styleUrl: './vokabular-mc.css'
})
export class VokabularMc implements OnInit{

  clicked: string [] [] = [];  // array das ausgewählte Antworten managt
  isCorrect :boolean [] = [];  //speichert an der Stelle im Laufe des Programms, ob es richtig ist an der Stelle Index
  isFalse: boolean [] = [];  //speichert an der Stelle im Laufe des Programms, ob es falsch ist an der Stelle Index
  result: string [] = [];  //Für das Feedback
  actualQuestionIndex: number = 0;  // Ein Index der das aktuelle Wort darstellt
  answerChecked = false;  //Variabel die überprüft, ob Antwort geprüft worden ist
  quizFinished: boolean = false; //Boolean der anzeigt, ob das Quiz fertig ist oder nicht.

  answers : VocabularyDTO [] [] = [];
  questions: VocabularyDTO [] = [];
  CheckDTO!: CheckMultipleChoiceDTO;

  //Aufruf von der Service-Komponente
  constructor(private vokabService: VokabularService) {
  }

  // Initialisierung der Multiple-Choice-Aufgabe bzw. der Fragen und Antwortmöglichkeiten
  ngOnInit() {
    const savedState = localStorage.getItem('quiz_state');
    if(savedState) {
      const data = JSON.parse(savedState);
      if(data.quizFinished) {
        localStorage.removeItem('quiz_state');
        this.loadRandomWord('easy');
        return;
      }
      this.questions = data.questions;
      this.answers = data.answers;
      this.actualQuestionIndex = data.actualQuestionIndex;
      this.isCorrect = data.isCorrect;
      this.isFalse = data.isFalse;
      this.clicked = data.clicked;
      this.result = data.result;

      this.updateCheckDTO();
      console.log("Fortschritt wiederhergestellt bei Index:", this.actualQuestionIndex);
    }
    else {
      this.loadRandomWord('easy');
    }
  }

  saveProgress() {
    console.log("Speichere");
    const gameState = {
      questions: this.questions,
      answers: this.answers,
      actualQuestionIndex: this.actualQuestionIndex,
      isCorrect: this.isCorrect,
      isFalse: this.isFalse,
      clicked: this.clicked,
      result: this.result,
      quizFinished: this.quizFinished
    }
    localStorage.setItem('quiz_state', JSON.stringify(gameState));
    console.warn("DATEN GESPEICHERT:", localStorage.getItem('quiz_state'));
  }

  loadRandomWord(difficulty: string) {
    const requests = [];

    // Wir erstellen 10 "Aufträge"
    for (let i = 0; i < 10; i++) {
      const request = this.vokabService.loadRandomVocabulary(difficulty).pipe(
        switchMap(vocab =>
          this.vokabService.loadVocabularies(vocab.englishWord, difficulty).pipe(
            map(answerOptions => ({ vocab, answerOptions }))
          )
        )
      );
      requests.push(request);
    }

    forkJoin(requests).subscribe({
      next: (results: any[]) => {
        // Duplikate filtern basierend auf dem Wort oder einer ID
        const uniqueResults: {vocab: any, answers: any} [] = [];
        const usedWords = new Set<string>();

        results.forEach(res => {
          if (!usedWords.has(res.vocab.englishWord)) {
            usedWords.add(res.vocab.englishWord);
            uniqueResults.push(res);
          }
        });
        this.questions = [];
        this.answers = [];
        this.clicked = [];
        // Jetzt befüllen wir die Arrays nur mit den Unikaten
        uniqueResults.forEach((res, index) => {
          if (index < 10) { // Nur die ersten 10 nehmen
            this.questions[index] = res.vocab;
            this.answers[index] = res.answers;
            this.clicked[index] = [];
          }
        });

        this.updateCheckDTO();
        this.saveProgress();
      }
    });
  }

  // Diese Methode baut das CheckDTO immer passend zur aktuellen Frage zusammen
  updateCheckDTO() {
    const vocab = this.questions[this.actualQuestionIndex];
    const options = this.answers[this.actualQuestionIndex];

    if (vocab && options) {
      this.CheckDTO = {
        correctAnswer: vocab.englishWord,
        index: this.actualQuestionIndex,
        clicked: this.clicked, // Übergibt das gesamte Array-System
        options: options.map(v => v.englishWord)
      };
      this.answerChecked = false; // Reset für neue Frage
    }
  }

  checkAnswer() {
    this.vokabService.checkAnswer(this.CheckDTO).subscribe({
      next: (result) => {
        console.log('Antwort geprüft:', result);
        this.result[this.actualQuestionIndex] = result.message;
        console.log('Anzeige:'+ result.message);
        this.isCorrect[this.actualQuestionIndex] = result.correct;
        this.isFalse[this.actualQuestionIndex] = !result.correct;
        this.answerChecked = true;
        this.saveProgress();
      },
      error: (error) => console.error(error)
    });
  }

  // Diese Methode berechnet den Fortschritt, aber anhand der Aufgaben nicht, ob sie richtig sind.
  calculateProgress(): number {
    if(!this.questions || this.questions.length === 0)
      return 0;
    return ((this.actualQuestionIndex + 1)/ this.questions.length) * 100;
  }

  /**
   * Toggle-Auswahl für eine Multiple-Choice-Frage.
   *
   *   Wird aufgerufen, wenn eine Checkbox angeklickt wird.
   *   Fügt die Option zum Array `ausgewaehlt[index]` hinzu,
   *   wenn sie aktiviert wird.
   *   Entfernt die Option wieder aus `ausgewaehlt[index]`,
   *   wenn sie deaktiviert wird.
   *   Stellt sicher, dass das Array für die Frage existiert,
   *   bevor Elemente hinzugefügt oder entfernt werden.
   */
  toggleClick(option: string, index: number, event: any) {
    if(!this.clicked[index]) {
      this.clicked[index] = [];
    }
    if (event.target.checked) {
      this.clicked[index].push(option);
    } else {
      this.clicked[index] = this.clicked[index].filter(a => a !== option);
    }
  }

  // Iteriert durch unsere Fragen nach hinten und schaut,
  // ob eine Frage nicht beantwortet worden ist und stoppt dann erstmal an der Stelle.
  questionBefore() {
    if(this.actualQuestionIndex >= 0) {
      this.actualQuestionIndex--;
      this.updateCheckDTO();
    }
  }

  // Iteriert durch unsere Fragen mach vorne und schaut,
  // ob eine Frage nicht beantwortet worden ist und stoppt dann erstmal an der Stelle.
  nextQuestion() {
    if (this.actualQuestionIndex < this.questions.length - 1) {
      this.actualQuestionIndex++;
      this.saveProgress()
      this.updateCheckDTO();
    } else {
      this.finishQuiz();
    }
  }

  finishQuiz(): boolean{
    this.quizFinished=true;
    localStorage.removeItem('quiz_state')
    return true;
  }

  restartQuiz() {
    localStorage.removeItem('quiz_state');

    this.actualQuestionIndex = 0;
    this.answerChecked = false;
    this.quizFinished = false;

    this.questions = [];
    this.answers = [];
    this.isCorrect = [];
    this.isFalse = [];
    this.clicked = [];
    this.result = [];

    console.log("Das Quiz wurde neu gestartet.");

    this.loadRandomWord("easy");
  }
}

