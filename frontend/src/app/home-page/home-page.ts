import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { RouterModule } from '@angular/router';

@Component({
  selector: 'app-home-page',
  templateUrl: './home-page.html',
  styleUrl: './home-page.css',
  imports: [CommonModule, RouterModule]
 })
export class HomePage {

  snackbarVisible = false;
  snackbarMessage = '';

  showSnackbar(message: string) {
    this.snackbarMessage = message;
    this.snackbarVisible = true;

    setTimeout(() => {
      this.snackbarVisible = false;
    }, 5000); // disappear after 3 sec
  }

  continueLearning() {
    this.showSnackbar("Es geht später weiter, diese Implementierung fehlt noch :)");
  }
}
