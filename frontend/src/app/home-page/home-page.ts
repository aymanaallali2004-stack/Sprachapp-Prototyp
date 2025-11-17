import { Component } from '@angular/core';

@Component({
  selector: 'app-home-page',
  imports: [],
  templateUrl: './home-page.html',
  styleUrl: './home-page.css'
})
export class HomePage {

  continueLearning() {
    // später: Router zu aktueller Lektion
    alert('Weiterlernen – hier routen wir später zur aktuellen Übung');
  }

}
