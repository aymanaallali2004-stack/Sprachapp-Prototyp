import { Injectable } from '@angular/core';

@Injectable({
  providedIn: 'root'
})
export class VokabularService {

  private words = [
    [{de: 'Hallo!', fr: 'Salut!'},
      {de: 'Wie geht es dir?', fr: 'Ca va?'},
      {de: 'Was machst du?', fr: 'Que fais-tu?'},
      {de: 'Wie heißt du?', fr: "Comme tu t'appelle?"},
      {de: 'Wo wohnst du?', fr: "Oue est-ce que tu habite?"}]

    , [{de: 'Ich heiße!', fr: "Je m'appelle"},
      {de: 'Wie alt bist du?', fr: 'Quel âge as-tu?'},
      {de: 'Woher kommst du?', fr: "D'où viens-tu?"},
      {de: 'schön', fr: 'beau/belle'}]];


  constructor() {
  }

  public getArray(i: number): { de: string; fr: string } [] {
    if (i >= 0 && i < this.words.length) {
      return this.words[i];
    }
    return [];
  }

  getOptions(correctEntry: string) {
    const falseEntry: { de: string, fr: string } [] = [];

    for (let array of this.words) {
      for (let w of array) {
        if (w.fr !== correctEntry) {
          falseEntry.push(w);
        }
      }
    }
    falseEntry.sort(() => 0.5 - Math.random());

    const wrongWords = falseEntry.slice(0, 2);

    const allWords = this.words.flat();
    const rightOption = allWords
      .find(w => w.fr === correctEntry)!;

    const allOptions: { de: string, fr: string }[] = [
      rightOption,
      wrongWords[0],
      wrongWords[1]
    ];

    return allOptions.sort(() => 0.5 - Math.random());
  }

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
