import { Component, signal } from '@angular/core';
import {RouterOutlet, Router, RouterLink} from '@angular/router';

import {Navbar} from './navbar/navbar';

@Component({
  selector: 'app-root',
  imports: [RouterOutlet, Navbar, RouterLink],
  standalone: true,
  templateUrl: './app.html',
  styleUrl: './app.css',
})
export class App {


  constructor(public router: Router) {
  }

  protected readonly title = signal('sep');
}
