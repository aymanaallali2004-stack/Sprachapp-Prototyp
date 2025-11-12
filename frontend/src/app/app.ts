import {Component, signal} from '@angular/core';
import {RouterOutlet, RouterLink, Router} from '@angular/router';
import {VokabularMc} from './Aufgabentypen/vokabular-mc/vokabular-mc';

@Component({
  selector: 'app-root',
  templateUrl: './app.html',
  styleUrls: ['./app.css'],
  standalone: true,
  imports: [VokabularMc, RouterOutlet, RouterLink]

})
export class App {

  constructor(public router: Router) {
  }
  protected readonly title = signal('sep');
  linkttext = 'Zum Multiple Choice'; // Das ist nur für die Anzeige
  onClickLink() { // Das ist eine Methode die, das den Linktext verschwinden lässt.
    this.linkttext="";
  }
}
