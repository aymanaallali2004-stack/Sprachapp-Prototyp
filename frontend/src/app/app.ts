import { Component, signal } from '@angular/core';
import {RouterOutlet, Router} from '@angular/router';

import {Navbar} from './navbar/navbar';

@Component({
  selector: 'app-root',
  imports: [RouterOutlet, Navbar],
  standalone: true,
  templateUrl: './app.html',
  styleUrl: './app.css',
})
export class App {


  constructor(public router: Router) {
  }

  protected readonly title = signal('sep');
}
