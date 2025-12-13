import { Injectable } from '@angular/core';
import {CheckMultipleChoiceDTO} from '../../interfaces/CheckMultipleChoiceDTO';
import {MultipleChoiceResultDTO} from '../../interfaces/MultipleChoiceResultDTO';
import {HttpClient} from '@angular/common/http';
import {Observable} from 'rxjs';
import {VocabularyDTO} from '../../interfaces/VocabularyDTO';

@Injectable({
  providedIn: 'root'
})
export class VokabularService {


  constructor(private http: HttpClient) {
  }
  // Mock-Daten
  private words = [
    [{de: 'Hallo!', en: 'Hello!'},
      {de: 'Wie geht es dir?', en: 'How are you?'},
      {de: 'Was machst du?', en: 'What are you doing?'},
      {de: 'Wie heißt du?', en: "What is your name?"},
      {de: 'Wo wohnst du?', en: "Where do you live?"}]

    , [{de: 'Ich heiße...!', en: "My name is...!"},
      {de: 'Wie alt bist du?', en: 'How old are you?'},
      {de: 'Woher kommst du?', en: "Where are you from?"},
      {de: 'schön', en: 'beautiful'}]];


  checkAnswer(request: CheckMultipleChoiceDTO): Observable<MultipleChoiceResultDTO> {
    return this.http.post<MultipleChoiceResultDTO>(
      '/api/multiple-choice/check',
      request
    );
  }

  loadVocabularies(correctAnswer: string, difficulty: string): Observable<VocabularyDTO[]> {
    return this.http.get<VocabularyDTO[]>(
      'api/multiple-choice/exercises/vocabularies',
      {
        params: {
          correctAnswer: correctAnswer,
          difficulty: difficulty
        }
      }
    );
  }

  loadRandomVocabulary(difficulty: string): Observable<VocabularyDTO> {
    return this.http.get<VocabularyDTO>('api/multiple-choice/exercises/randomVocabulary',
      {
        params: {
          difficulty: difficulty
        }
      }
      );
  }

  //Gibt das Array an einer Stelle im Wörter Array, nimmt ein Index entgegen, von dem er dann das Array ausgibt.
  public getArray(i: number): { de: string; en: string } [] {
    if (i >= 0 && i < this.words.length) {
      return this.words[i];
    }
    return [];
  }

  //Nimmt ein String-Parameter entgegen und
  // erstellt anhand dieser Information ein Pool an Antwortmöglichkeiten
  // mithilfe der richtigen Antwort.
  getOptions(correctEntry: string) {
    const falseEntry: { de: string, en: string } [] = [];

    //Verschachtelte Schleife um durch das Array zu iterieren. Sortiert die falschen Möglichkeiten aus.
    for (let array of this.words) {
      for (let w of array) {
        //Aktuelles Wort im Array wird mit der richtigen Option verglichen und dann in ein Array gepusht,
        // das falsche Antworten enthält.
        if (w.en !== correctEntry) {
          falseEntry.push(w);
        }
      }
    }
    //Array mit falschen Einträgen wird zufällig durchmischt.
    falseEntry.sort(() => 0.5 - Math.random());

    //Wird aufgeteilt in drei Elemente, diese werden anschließend in einem neuen Array gespeichert.
    const wrongWords = falseEntry.slice(0, 2);

    //Variabel die, die ganzen Array Elemente enthält
    const allWords = this.words.flat();
    //Hier wird mithilfe von allWords nach dem Element gesucht, das richtig ist.
    const rightOption = allWords
      .find(w => w.en === correctEntry)!;

    //Hier werden die Optionen gespeichert mit jeweils einer richtigen Antwort und zwei falschen.
    const allOptions: { de: string, en: string }[] = [
      rightOption,
      wrongWords[0],
      wrongWords[1]
    ];

    return allOptions.sort(() => 0.5 - Math.random());
  }

  // Methode die, dei richtige Antwort entgegennimmt,
  // sowie einen Index um alle Arrays zu managen, auch enthält er das Optionen-Array
  // damit er schauen kann, welches richtig ist und welches nicht. Es enthält ein Array
  // angibt, ob ein Array angeklickt wurde oder nicht, es funktioniert mit der ToggleClick Funktion
  // Und zu guter Letzt ein String Array, dass die Textanzeige für jede Aufgabe enthält.
  // Die Methode prüft, ob die Eingabe richtig ist.
  checkTheResult(rightAnswer: string, index: number, theOptions: { de: string; en: string }[],
                 clicked: string[] [], result: string[]): boolean {
    if (clicked[index].length === 0 || !clicked[index]) {
      result[index] = 'Wähle eine Antwort aus!';
      return false;
    }

    const falseAnswers: string [] = [];
    for (let i = 0; i < theOptions.length; i++) {
      if (theOptions[i].en !== rightAnswer) {
        falseAnswers.push(theOptions[i].en);
      }
    }

    const allFalseTickedAnswers =
      falseAnswers.every(opt => clicked[index].includes(opt));

    const rightAnswers =
      !clicked[index].includes(rightAnswer);

    if (allFalseTickedAnswers && rightAnswers) {
      result[index] = "Super!";
      return true;
    } else {
      result[index] = "Versuche es nochmal!";
      return false;
    }
  }
}
