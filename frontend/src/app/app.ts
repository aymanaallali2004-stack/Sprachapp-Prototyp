import { Component, signal } from '@angular/core';
import { RouterOutlet, Routerlink, Router } from '@angular/router';

import {Navbar} from './navbar/navbar';

@Component({
  selector: 'app-root',
  imports: [RouterOutlet, Navbar, Routerlink],
  standalone: true,
  templateUrl: './app.html',
  styleUrl: './app.css',
})
export class App {


  constructor(public router: Router) {
  }

  protected readonly title = signal('sep');

  linkttext = 'Zum Multiple Choice'; // Das ist nur für die Anzeige
}
