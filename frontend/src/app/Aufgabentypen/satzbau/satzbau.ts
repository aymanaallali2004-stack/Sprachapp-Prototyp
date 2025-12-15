import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
//import { RouterLink } from '@angular/router';

@Component({
  selector: 'app-satzbau',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './satzbau.html',
  styleUrl: './satzbau.css'
})
export class Satzbau {

  // TODO: Mit Backend ersetzen
  zuUbersetzen = "I like to learn SEP as a Test"
  auswahlSorted = ['Ich', 'lerne', 'gerne', 'SEP', 'als', 'Test', 'Heute', 'dabei', 'Zuhause'];
  gegebeneLoesung: string[] = [];
  loesungsWort = "Ich lerne gerne SEP als Test";
  auswahl = this.shuffle(this.auswahlSorted);

  shuffle(arr: string[]) {
    return [...arr].sort(() => Math.random() - 0.5);
  }

  private ausgewaehltesWort: string | null = null;

  snackbarVisible = false;
  snackbarMessage = '';


  backToBottom() {
    if (this.gegebeneLoesung.length === 0) return;

    this.auswahl.push(...this.gegebeneLoesung);
    this.gegebeneLoesung = [];
  }

  checkLoesung() {
    const gebauterSatz = this.gegebeneLoesung.join(' ').trim();
    if (gebauterSatz == this.loesungsWort) {
      this.snackbarMessage = "Richtig!"
    } else {
      this.snackbarMessage = "Falsch!"
    }
    this.snackbarVisible = true;
    setTimeout(() => {
      this.snackbarVisible = false;
    }, 2000); // disappear after 2 sec
  }

  onDragStart(event: DragEvent, wort: string) {
    this.ausgewaehltesWort = wort;
  }

  allowDrop(event: DragEvent) {
    event.preventDefault(); // nötig für Drop
  }

  onDrop(event: DragEvent, ziel: 'auswahl' | 'gegebeneLoesung') {
    event.preventDefault();

    if (!this.ausgewaehltesWort) return;

    // Wort aus beiden Listen entfernen (damit du es verschieben kannst)
    this.auswahl = this.auswahl.filter(w => w !== this.ausgewaehltesWort);
    this.gegebeneLoesung = this.gegebeneLoesung.filter(w => w !== this.ausgewaehltesWort);

    // Wort der richtigen Liste hinzufügen
    if (ziel === 'auswahl') {
      this.auswahl.push(this.ausgewaehltesWort);
    } else {
      this.gegebeneLoesung.push(this.ausgewaehltesWort);
    }
    this.ausgewaehltesWort = null;
  }

  shuffleAuswahl() {
    this.auswahl = [...this.auswahl].sort(() => Math.random() - 0.5);
  }
}



