import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { VokabularService } from '../vok-service/vokabular';
import { RouterLink, ActivatedRoute } from '@angular/router';
import { VocabularyDTO } from '../../interfaces/VocabularyDTO';
import { forkJoin } from 'rxjs';
import { switchMap, map } from 'rxjs';
import { AuthService } from '../../auth/auth.service';

@Component({
  selector: 'app-vokabular-mc',
  templateUrl: './vokabular-mc.html',
  standalone: true,
  imports: [CommonModule, RouterLink],
  styleUrl: './vokabular-mc.css'
})
export class VokabularMc implements OnInit {

  clicked: string[][] = [];  // array das ausgewählte Antworten managt
  isCorrect: boolean[] = [];  //speichert an der Stelle im Laufe des Programms, ob es richtig ist an der Stelle Index
  isFalse: boolean[] = [];  //speichert an der Stelle im Laufe des Programms, ob es falsch ist an der Stelle Index
  result: string[] = [];  //Für das Feedback
  actualQuestionIndex: number = 0;  // Ein Index der das aktuelle Wort darstellt
  answerChecked = false;  //Variabel die überprüft, ob Antwort geprüft worden ist
  quizFinished: boolean = false; //Boolean der anzeigt, ob das Quiz fertig ist oder nicht.

  answers: VocabularyDTO[][] = [];
  questions: VocabularyDTO[] = [];
  CheckDTO!: {
    vocabularyId: number;
    options: string[];
    index: number;
    correctAnswer: string;
    userId: number | null;
    clicked: string[][];
    language: string;
  };

  currentLanguage: string = 'English';

  //Aufruf von der Service-Komponente
  constructor(private vokabService: VokabularService,
    private authService: AuthService, private route: ActivatedRoute) {
  }

  //Hier werden die Fragen und Antwortoptionen initialisiert. Außerdem wird hier geprüft, ob es ein aktuellen gespeicherten Zustand vom Nutzer existiert.
  ngOnInit() {
    const routeLang = this.route.snapshot.data['language'];
    if (routeLang) {
      this.currentLanguage = routeLang;
      localStorage.setItem('selectedLanguage', routeLang);
    } else {
      this.currentLanguage = localStorage.getItem('selectedLanguage') || 'English';
    }

    const savedState = localStorage.getItem(this.getStorageKey());
    if (savedState) {
      try {
        const data = JSON.parse(savedState);

        if (data && data.questions && data.questions.length > 0) {
          this.questions = data.questions;
          this.answers = data.answers;
          this.actualQuestionIndex = data.actualQuestionIndex || 0;
          this.isCorrect = data.isCorrect || [];
          this.isFalse = data.isFalse || [];
          this.clicked = data.clicked || [];
          this.result = data.result || [];

          this.updateCheckDTO();
        } else {
          this.loadRandomWord('easy', false);
        }
      } catch (e) {
        console.error("Fehler beim Laden des State:", e);
        this.loadRandomWord('easy', false);
      }
    } else {
      this.loadRandomWord('easy', false);
    }
  }

  //Erstellt für jeden User einen Key für die derzeitige Session.
  private getStorageKey(): string {
    const userId = this.authService.getUserId();
    // Falls keine ID da ist (nicht eingeloggt), nutzen wir einen Gast-Key
    return userId ? `quiz_state_user_${userId}` : 'quiz_state_guest';
  }

  //Methode speichert den Fortschritt des Nutzers zum aktuellen Stand, wichtig damit der Nutzer auch die Seite zwischenzeitig verlassen kann.
  saveProgress() {
    //Gäste werden nicht gespeichert.
    const key = this.getStorageKey();
    if (key === 'quiz_state_guest') return;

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
    localStorage.setItem(this.getStorageKey(), JSON.stringify(gameState));
    console.warn("DATEN GESPEICHERT:", localStorage.getItem(this.getStorageKey()));
  }

  /**
   * @param difficulty Anhand des Schwierigkeitsgrades wird ein Wort aus der Datenbank geladen zudem die Antwortmöglichkeiten geladen werden.
   * Das wird mithilfe eines ForkJoins realisiert, weil es sonst zu asynchronen Datenzuständen kommt. Anschließend werden die Daten auf den Arrays kopiert.
   * Anmerkung: Um Duplikate zu vermeiden, lade ich extra mehr Vokabeln aus der Datenbank und filtere sie dann anschließend auf Unikate,
   * damit Vokabeln nicht doppelt abgefragt werden.
   * @param isPhrase
   */
  loadRandomWord(difficulty: string, isPhrase: boolean) {
    const requests = [];

    const lang = this.currentLanguage;

    // Wir erstellen 15 "Aufträge"
    for (let i = 0; i < 15; i++) {
      const request = this.vokabService.loadRandomVocabulary(difficulty, false).pipe(
        switchMap(vocab => {
          const word = lang === 'French' ? vocab.frenchWord : vocab.englishWord;
          return this.vokabService.loadVocabularies(word, difficulty, false, lang).pipe(
            map(answers => ({ vocab, answers }))
          );
        })
      );
      requests.push(request);
    }
    forkJoin(requests).subscribe({
      next: (results: any[]) => {
        // Duplikate filtern basierend auf dem Wort oder einer ID
        const uniqueResults: { vocab: any, answers: any }[] = [];
        const usedIds = new Set<number>();

        results.forEach(res => {
          if (!usedIds.has(res.vocab.vocabularyId)) {
            usedIds.add(res.vocab.vocabularyId);
            uniqueResults.push(res);
          }
        });
        this.questions = [];
        this.answers = [];
        this.clicked = [];
        // Array mit Unikaten befüllen.
        uniqueResults.forEach((res, index) => {
          if (index < 10) { // Nur die ersten 10 nehmen
            // Filter instructions to remove options that do not have a translation for the current language
            const lang = this.currentLanguage;
            res.answers = res.answers.filter((a: VocabularyDTO) => {
              const word = lang === 'French' ? a.frenchWord : a.englishWord;
              return word && word.trim() !== '';
            });

            // Also check if the main word itself is valid
            const mainWord = lang === 'French' ? res.vocab.frenchWord : res.vocab.englishWord;
            if (mainWord && mainWord.trim() !== '' && res.answers.length > 0) {
              this.questions.push(res.vocab);
              this.answers.push(res.answers);
              this.clicked.push([]);
              // Note: reusing push instead of index assignment to keep arrays synced and dense
            }
          }
        });
        this.updateCheckDTO();
        this.saveProgress();
        console.log("test")
      }
    });
  }

  // Diese Methode baut das CheckDTO immer passend zur aktuellen Frage zusammen.
  updateCheckDTO() {
    // 1. Sicherstellen, dass die Arrays überhaupt existieren
    if (!this.questions || !this.answers) {
      console.warn("UpdateCheckDTO: Arrays sind noch nicht initialisiert.");
      return;
    }

    const vocab = this.questions[this.actualQuestionIndex];
    const options = this.answers[this.actualQuestionIndex];
    const lang = this.currentLanguage;

    // 2. Prüfen, ob an diesem Index wirklich Daten liegen
    if (vocab && options) {
      const correctWord = lang === 'French' ? vocab.frenchWord : vocab.englishWord;
      const optionsWords = options.map(v => lang === 'French' ? v.frenchWord : v.englishWord);

      this.CheckDTO = {

        userId: this.authService.getUserId(),
        vocabularyId: vocab.vocabularyId,
        correctAnswer: correctWord,
        index: this.actualQuestionIndex,
        clicked: this.clicked, // Übergibt das gesamte Array-System
        options: optionsWords,
        language: lang
      };
      this.answerChecked = false;
    } else {
      console.error("UpdateCheckDTO: Kein Vocab oder Options am Index", this.actualQuestionIndex);
    }
    console.log("Hier gucken:" + JSON.stringify(this.CheckDTO))
  }

  getWord(vocabulary: VocabularyDTO): string {
    return this.currentLanguage === 'French' ? vocabulary.frenchWord : vocabulary.englishWord;
  }

  //Methode die den Service ruft, um Nutzereingaben zu überprüfen.
  checkAnswer() {
    console.log("DEBUG SEND:", JSON.stringify(this.CheckDTO));
    this.vokabService.checkAnswer(this.CheckDTO).subscribe({
      next: (result) => {
        console.log('Antwort geprüft:', result);
        this.result[this.actualQuestionIndex] = result.message;
        console.log('Anzeige:' + result.message);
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
    if (!this.questions || this.questions.length === 0)
      return 0;
    return ((this.actualQuestionIndex + 1) / this.questions.length) * 100;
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
    if (!this.clicked[index]) {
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
    if (this.actualQuestionIndex >= 0) {
      this.actualQuestionIndex--;
      this.updateCheckDTO();
    }
  }

  // Iteriert durch unsere Fragen mach vorne und schaut,
  // ob eine Frage nicht beantwortet worden ist und stoppt dann erstmal an der Stelle.
  nextQuestion() {
    if (this.actualQuestionIndex < this.questions.length - 1) {
      this.actualQuestionIndex++;
      this.updateCheckDTO();
      this.saveProgress();
    } else {
      this.finishQuiz();
      this.saveProgress();
    }
  }

  //Beendet das Quiz, indem es den State einer Session löscht und die Variabel @quizFinished auf true setzt.
  finishQuiz() {
    this.quizFinished = true;
    localStorage.removeItem(this.getStorageKey())
  }

  //Startet das Quiz neu, indem es die ganzen Werte zurücksetzt, anschließend wird this.loadRandomWord aufgerufen.
  restartQuiz() {
    localStorage.removeItem(this.getStorageKey());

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

    this.loadRandomWord("easy", false);
  }
}

