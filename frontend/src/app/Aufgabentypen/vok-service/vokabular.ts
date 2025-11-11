import { Injectable } from '@angular/core';

@Injectable({
  providedIn: 'root'
})
export class VokabularService {

  private  wörter = [
     [{de: 'Hallo!' , fr: 'Salut!'},
      {de: 'Wie geht es dir?', fr: 'Ca va?'},
      {de: 'Was machst du?' , fr: 'Que fais-tu?'},
      {de: 'Wie heißt du?', fr: "Comme tu t'appelle?"},
      {de: 'Woher wohnst du?', fr: "Oue est-ce que tu habite?"}]

    ,[{de: 'Ich heiße!', fr: "Je m'appelle"},
      {de: 'Wie alt bist du?', fr: 'Quel âge as-tu?'},
      {de: 'Woher kommst du?', fr: "D'où viens-tu?"},
      {de: 'schön' , fr: 'bon'}] ];


  constructor(){
  }

  public getArray(i: number) : { de: string; fr: string } [] {
    if(i >=0 && i < this.wörter.length) {
      return this.wörter[i];
    }
    return [];
  }

  public getAllArray(): {de: string, fr:string} [] [] {
    return this.wörter;
  }

  holeZufälligesWort(array: {de: string, fr: string} []) {
    const i = Math.floor(Math.random() * array.length);
    return array[i];
  }

  holeOptionen(korrekteEingabe: string) {
    const falscheEingabe: {de: string, fr: string} [] = [];

    for(let array of this.wörter) {
      for (let w of array) {
        if (w.fr !== korrekteEingabe) {
          falscheEingabe.push(w);
        }
      }
    }
    falscheEingabe.sort(() => 0.5 - Math.random());

    const falscheAuswahl = falscheEingabe.slice(0, 2);

    const alleWörter = this.wörter.flat();
    const richtigeOption = alleWörter
      .find(w => w.fr === korrekteEingabe)!;

    const alleOptionen: {de: string, fr: string}[] = [
      richtigeOption,
      falscheAuswahl[0],
      falscheAuswahl[1]
    ];

    return alleOptionen.sort(() => 0.5 - Math.random());
  }

  pruefeDieEingabe(richtigeAntwort: string, index: number, dieOptionen : { de: string , fr: string} [],
                   ausgewählte: string [] [] = [], ergebnis: string [] = []): boolean {

    if(ausgewählte[index].length === 0 || !ausgewählte[index]) {
      ergebnis[index] = 'Wähle eine Antwort aus!';
      return false;
    }

    const falscheAntworten:  string []= [];
    for(let i = 0; i < dieOptionen.length; i++) {
      if(dieOptionen[i].fr !== richtigeAntwort) {
        falscheAntworten.push(dieOptionen[i].fr);
      }
    }
    const alleFalschausgewählt =
      falscheAntworten.every(opt => ausgewählte[index].includes(opt));

    const richtigNichtAusgewaelt =
      !ausgewählte[index].includes(richtigeAntwort);

    if(alleFalschausgewählt && richtigNichtAusgewaelt) {
      ergebnis[index] = "Richtig";
      return true;
    }
    else{
      ergebnis[index] = "Falsch";
      return false;
    }
  }

}
