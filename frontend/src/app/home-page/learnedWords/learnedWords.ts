import {Component, OnInit} from '@angular/core';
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
export class LearnedWords implements OnInit{

  userId: number = Number(localStorage.getItem('userId'));
  learnedVocabulary: VocabularyDTO [] | null = null;
  word: VocabularyDTO | null = null;
  constructor(private progressService: ProgressService) {
  }

  ngOnInit(): void {
    this.getLearnedWords();
  }

  getLearnedWords() {

     this.progressService.getLearnedWords(this.userId).subscribe(data => {
      this.learnedVocabulary = data.slice(0, 10)})
  }

}
