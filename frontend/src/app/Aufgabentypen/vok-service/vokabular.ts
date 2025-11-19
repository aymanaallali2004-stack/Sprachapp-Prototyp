import { Injectable } from '@angular/core';

@Injectable({
  providedIn: 'root'
})
export class VokabularService {

  // Mock-Daten
  private words = [
    [{de: 'Hallo!', fr: 'Hello!'},
      {de: 'Wie geht es dir?', fr: 'How are you?'},
      {de: 'Was machst du?', fr: 'What are you doing?'},
      {de: 'Wie heißt du?', fr: "What is your name?"},
      {de: 'Wo wohnst du?', fr: "Where do you live?"}]

    , [{de: 'Ich heiße...!', fr: "My name is...!"},
      {de: 'Wie alt bist du?', fr: 'How old are you?'},
      {de: 'Woher kommst du?', fr: "Where are you from?"},
      {de: 'schön', fr: 'beautiful'}]];


  constructor() {
  }

  //Gibt das Array an einer Stelle im Wörter Array, nimmt ein Index entgegen, von dem er dann das Array ausgibt.
  public getArray(i: number): { de: string; fr: string } [] {
    if (i >= 0 && i < this.words.length) {
      return this.words[i];
    }
    return [];
  }

  //Nimmt ein String-Parameter entgegen und
  // erstellt anhand dieser Information ein Pool an Antwortmöglichkeiten
  // mithilfe der richtigen Antwort.
  getOptions(correctEntry: string) {
    const falseEntry: { de: string, fr: string } [] = [];

    //Verschachtelte Schleife um durch das Array zu iterieren. Sortiert die falschen Möglichkeiten aus.
    for (let array of this.words) {
      for (let w of array) {
        //Aktuelles Wort im Array wird mit der richtigen Option verglichen und dann in ein Array gepusht,
        // das falsche Antworten enthält.
        if (w.fr !== correctEntry) {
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
      .find(w => w.fr === correctEntry)!;

    //Hier werden die Optionen gespeichert mit jeweils einer richtigen Antwort und zwei falschen.
    const allOptions: { de: string, fr: string }[] = [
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
  checkTheResult(rightAnswer: string, index: number, theOptions: { de: string, fr: string } [],
                   clicked: string [] [], result: string []): boolean {
    if (clicked[index].length === 0 || !clicked[index]) {
      result[index] = 'Wähle eine Antwort aus!';
      return false;
    }

    const falseAnswers: string [] = [];
    for (let i = 0; i < theOptions.length; i++) {
      if (theOptions[i].fr !== rightAnswer) {
        falseAnswers.push(theOptions[i].fr);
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
