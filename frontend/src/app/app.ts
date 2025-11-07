import { Component, signal } from '@angular/core';
import { RouterOutlet } from '@angular/router';
import { Profil } from './profil/profil';


@Component({
  selector: 'app-root',
  imports: [RouterOutlet, Profil],
  templateUrl: './app.html',
  styleUrl: './app.css'
})
export class App {
  protected readonly title = signal('sep');
}
