// Importiert grundlegende Angular-Funktionen
import {Component, inject} from '@angular/core';
// Router wird für Navigation benötigt
import { Router } from '@angular/router';
// RouterModule ermöglicht routerLink, routerLinkActive usw.
import { RouterModule } from '@angular/router';
// CommonModule enthält Direktiven wie *ngIf, *ngFor usw.
import { CommonModule } from '@angular/common';
import {BeginnerCourseService} from '../beginnerCourse/beginner-course.service';

@Component({
  standalone: true,
  selector: 'app-lektionsauswahl',
  templateUrl: './lektionsauswahl.html',
  styleUrls: ['./lektionsauswahl.css'],
  imports: [CommonModule, RouterModule]
})
export class Lektionsauswahl {
  constructor(private router: Router) {}

  private host = inject(BeginnerCourseService);
  // Sobald das auf einen Button geklickt wird "navigateTo('/..')" aufgerufen, der die Route schon bereitstellt
  navigateTo(route: string) {
    this.router.navigate([route]);
  }

  calculateProgressForBeginner() {
    return this.host.calculateProgress();
  }

  calculateMax() {
    return this.host.calculateMax();
  }
}
