import {Component, signal} from '@angular/core';
import {RouterOutlet, RouterLink, Router} from '@angular/router';

@Component({
  selector: 'app-root',
  templateUrl: './app.html',
  styleUrls: ['./app.css'],
  standalone: true,
  imports: [RouterOutlet, RouterLink]

})
export class App {

  constructor(public router: Router) {
  }
  protected readonly title = signal('sep');
  linkttext = 'Zum Multiple Choice'; // Das ist nur für die Anzeige
}
