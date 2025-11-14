import { Injectable } from '@angular/core';

@Injectable({
  providedIn: 'root'
})
export class VokabularService {

  private woerter = [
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
    if (i >= 0 && i < this.woerter.length) {
      return this.woerter[i];
    }
    return [];
  }

  public getAllArray(): { de: string, fr: string } [] [] {
    return this.woerter;
  }

  holeZufaelligesWort(array: { de: string, fr: string } []) {
    const i = Math.floor(Math.random() * array.length);
    return array[i];
  }

  holeOptionen(korrekteEingabe: string) {
    const falscheEingabe: { de: string, fr: string } [] = [];

    for (let array of this.woerter) {
      for (let w of array) {
        if (w.fr !== korrekteEingabe) {
          falscheEingabe.push(w);
        }
      }
    }
    falscheEingabe.sort(() => 0.5 - Math.random());

    const falscheAuswahl = falscheEingabe.slice(0, 2);

    const alleWoerter = this.woerter.flat();
    const richtigeOption = alleWoerter
      .find(w => w.fr === korrekteEingabe)!;

    const alleOptionen: { de: string, fr: string }[] = [
      richtigeOption,
      falscheAuswahl[0],
      falscheAuswahl[1]
    ];

    return alleOptionen.sort(() => 0.5 - Math.random());
  }

  pruefeDieEingabe(richtigeAntwort: string, index: number, dieOptionen: { de: string, fr: string } [],
                   ausgewaehlte: string [] [], ergebnis: string []): boolean {
    if (ausgewaehlte[index].length === 0 || !ausgewaehlte[index]) {
      ergebnis[index] = 'Wähle eine Antwort aus!';
      return false;
    }

    const falscheAntworten: string [] = [];
    for (let i = 0; i < dieOptionen.length; i++) {
      if (dieOptionen[i].fr !== richtigeAntwort) {
        falscheAntworten.push(dieOptionen[i].fr);
      }
    }

    const alleFalschausgewaehlt =
      falscheAntworten.every(opt => ausgewaehlte[index].includes(opt));

    const richtigNichtAusgewaelt =
      !ausgewaehlte[index].includes(richtigeAntwort);

    if (alleFalschausgewaehlt && richtigNichtAusgewaelt) {
      ergebnis[index] = "Richtig";
      return true;
    } else {
      ergebnis[index] = "Falsch";
      return false;
    }
  }
}
