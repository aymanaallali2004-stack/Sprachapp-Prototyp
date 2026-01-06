import {Component} from '@angular/core';
import {RouterModule} from '@angular/router';
import {ProgressService} from '../../progress/progress.service';
import {VocabularyDTO} from '../../interfaces/VocabularyDTO';

@Component ({
  selector: 'app-learned-words',
  standalone: true,
  templateUrl: './learnedWords.html',
  styleUrl: './learnedWords.css',
  imports: [RouterModule]
})
export class LearnedWords {

  userId: number = Number(localStorage.getItem('userId'));
  learnedVocabulary: VocabularyDTO [] | null = null;
  constructor(private progressService: ProgressService) {
  }

  ngOnInit(){
    this.getLearnedWords();
  }

  getLearnedWords() {
    this.progressService.getLearnedWords(this.userId);
  }

}
