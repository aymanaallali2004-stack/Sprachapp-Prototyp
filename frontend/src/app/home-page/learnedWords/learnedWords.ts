import {Component, OnInit} from '@angular/core';
import {RouterModule} from '@angular/router';
import {ProgressService} from '../../progress/progress.service';
import {VocabularyDTO} from '../../interfaces/VocabularyDTO';

@Component({
  selector: 'app-learned-words',
  standalone: true,
  templateUrl: './learnedWords.html',
  styleUrl: './learnedWords.css',
  imports: [RouterModule]
})
export class LearnedWords implements OnInit {

  // Der User der aktuellen Session wird zwischengespeichert
  userId: number = Number(localStorage.getItem('userId'));
  //Hier werden die Vokabeln des aktiven Users rein gepusht
  learnedVocabulary: VocabularyDTO [] | null = null;

  constructor(private progressService: ProgressService) {
  }

  //Zum starten der Komponente
  ngOnInit(): void {
    this.getLearnedWords();
  }

  //Methode holt sich die Vokabeln für alle Sprachen
  getLearnedWords() {
    this.progressService.getLearnedWords(this.userId).subscribe(data => {
      // Die geladenen Vokabeln werden angezeigt without limit
      this.learnedVocabulary = data
    })
    // Statt nur einer Sprache laden wir beide (oder alle verfügbaren)
    const english$ = this.progressService.getLearnedWords(this.userId, 'English');
    const french$ = this.progressService.getLearnedWords(this.userId, 'French');

    import('rxjs').then(({ forkJoin }) => {
      forkJoin([english$, french$]).subscribe({
        next: ([englishData, frenchData]) => {
          // Alles zusammenfügen
          const allData = [...englishData, ...frenchData];
          // Wir wollen hier vielleicht MEHR als 10 sehen?
          // Im Code stand slice(0, 10). Ich lasse es erstmal so, aber merged.
          // Wenn der User alle sehen will, sollte man das slice vielleicht entfernen oder vergrößern.
          // User Request war: 'französische worter in vokabeln ansehen'.
          // Ich erhöhe das Limit mal auf 50, damit man auch was sieht wenn man viel gelernt hat.
          this.learnedVocabulary = allData;
        },
        error: (err) => console.error('Fehler beim Laden der LearnedWords', err)
      });
    });
  }

}
