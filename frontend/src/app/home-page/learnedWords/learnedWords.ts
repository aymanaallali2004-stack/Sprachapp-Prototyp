import { Component, OnInit } from '@angular/core';
import { RouterModule } from '@angular/router';
import { ProgressService } from '../../progress/progress.service';
import { VocabularyDTO } from '../../interfaces/VocabularyDTO';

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
  learnedVocabulary: VocabularyDTO[] | null = null;

  constructor(private progressService: ProgressService) {
  }

  //Zum starten der Komponente
  ngOnInit(): void {
    this.getLearnedWords();
  }

  //Methode holt sich die Vokabeln, über den progressService vom Backend und lädt sie in das Vokabel Array rein
  getLearnedWords() {
    const language = localStorage.getItem('selectedLanguage') || 'English';
    this.progressService.getLearnedWords(this.userId, language).subscribe(data => {
      //Die geladenen Vokabeln werden auf 10 Elemente geschnitten, damit der User nicht im schlimmsten Fall von 100
      // Vokabeln überschwemmt wird, die er gelernt hat.
      this.learnedVocabulary = data.slice(0, 10)
    })
  }

}
