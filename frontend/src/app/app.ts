import { Component, signal } from '@angular/core';
import { RouterOutlet } from '@angular/router';
import {HomePage} from './features/home/home-page/home-page';
import {Navbar} from './navbar/navbar';

@Component({
  selector: 'app-root',
  imports: [RouterOutlet, HomePage, Navbar],
  templateUrl: './app.html',
  styleUrl: './app.css'
})
export class App {
  protected readonly title = signal('sep');
}
