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
    this.loadRandomWord('easy');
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

    // forkJoin führt alle 10 Aufträge aus und wartet, bis ALLE fertig sind
    forkJoin(requests).subscribe({
      next: (results: any[]) => {
        results.forEach((res, index) => {
          this.questions[index] = res.vocab;
          this.answers[index] = res.answerOptions;
          this.clicked[index] = []; // Initialisiere das Klick-Array für jede Frage
        });

        // Wenn alles bereit ist, bereite die erste Frage für das UI vor
        this.updateCheckDTO();
      },
      error: (err) => console.error('Fehler beim Laden der Daten', err)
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
      this.updateCheckDTO(); // WICHTIG:DTO für die neue Frage aktualisieren
    } else {
      this.quizFinished = true;
    }
  }
}

