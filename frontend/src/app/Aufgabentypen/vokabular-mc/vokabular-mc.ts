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
    for (let i = 0; i < 10; i++) {
      this.vokabService.loadRandomVocabulary(difficulty)
        .subscribe(vocab => {
            this.questions[i] = vocab;

            // Antworten laden
            this.vokabService.loadVocabularies(vocab.englishWord, difficulty)
              .subscribe(vocabulary => {
                  // Antworten an der gleichen Stelle speichern
                  this.answers[i] = vocabulary;

                  // CheckDTO erstellen, nachdem die Antworten geladen sind
                  this.CheckDTO = {
                    correctAnswer: vocab.englishWord,
                    index: this.actualQuestionIndex,
                    clicked: this.clicked,
                    options: this.answers[i].map(v => v.englishWord)
                  };
                },
                error => console.error('Vokabeln konnten nicht geladen werden', error));
          },
          error => console.error('Zufällige Vokabel konnte nicht geladen werden', error));
    }
  }

  checkAnswer() {
    this.vokabService.checkAnswer(this.CheckDTO).subscribe(result => {
      console.log('Antwort geprüft:', result);
      this.result[this.actualQuestionIndex] = result.result;
      this.isCorrect[this.actualQuestionIndex] = result.correct;
      this.isFalse[this.actualQuestionIndex] = !result.correct;
      this.answerChecked = true;
    }, error => console.error(error));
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

  /*
  * Diese Methode prüft die Eingabe, die sie als Parameter entgegennimmt, dabei ruft sie den Service auf, die
  * die eigentliche Logik implementiert.*/


  //Aktualisiert, ob eine Frage geprüft worden ist oder nicht.
  updateUIForQuestion() {
    !this.answerChecked;
  }

  // Iteriert durch unsere Fragen nach hinten und schaut,
  // ob eine Frage nicht beantwortet worden ist und stoppt dann erstmal an der Stelle.
  questionBefore() {
    let indexBefore = this.actualQuestionIndex-1;

    while(indexBefore>= 0 && !this.answerChecked) {
      indexBefore--;
    }
    if(indexBefore >= 0) {
      this.actualQuestionIndex = indexBefore;
      this.updateUIForQuestion()
    }
  }

  // Iteriert durch unsere Fragen mach vorne und schaut,
  // ob eine Frage nicht beantwortet worden ist und stoppt dann erstmal an der Stelle.
  nextQuestion() {
    if (!this.isFalse[this.actualQuestionIndex]) {

    let nextIndex = this.actualQuestionIndex + 1;

    if(nextIndex >= this.questions.length) {
      this.quizFinished = true;
      return;
    }
      while (nextIndex < this.questions.length && !this.answerChecked) {
        nextIndex++;
      }
      if (nextIndex < this.questions.length) {
        this.actualQuestionIndex = nextIndex;
        this.updateUIForQuestion();
      }
      else{
        this.quizFinished = true;
      }
    }
  }
}
