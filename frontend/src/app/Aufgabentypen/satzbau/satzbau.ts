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
  zuUbersetzen = "I like to learn SEP as a Test but we'll have to try and see how it reacts when I have such a long sentence that it has to flex"
  auswahl = ['Ich', 'lerne', 'gerne', 'SEP', 'als', 'Test', 'Icash', 'lerwdne', 'gerneawddawd', 'SEawdP', 'aawdls', 'Teawdawdfst', 'Icawfh', 'lerawfne', 'gerawfawfne', 'SawfEP', 'aawfls', 'Teawfawfst'];
  gegebeneLoesung: string[] = [];
  loesungsWort = "Ich lerne gerne SEP als Test";

  private ausgewaehltesWort: string | null = null;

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

    // Reset
    this.ausgewaehltesWort = null;
  }
}
