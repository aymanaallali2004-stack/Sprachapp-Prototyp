// Importiert grundlegende Angular-Funktionen
import {Component, inject, OnInit} from '@angular/core';
// Router wird für Navigation benötigt
import { Router } from '@angular/router';
// RouterModule ermöglicht routerLink, routerLinkActive usw.
import { RouterModule } from '@angular/router';
// CommonModule enthält Direktiven wie *ngIf, *ngFor usw.
import { CommonModule } from '@angular/common';
import {BeginnerCourseService} from '../beginnerCourse/beginner-course.service';
import {FormsModule} from '@angular/forms';
import { AdvancedCourseService } from '../advancedCourse/advanced-course.service';

@Component({
  standalone: true,
  selector: 'app-lektionsauswahl',
  templateUrl: './lektionsauswahl.html',
  styleUrls: ['./lektionsauswahl.css'],
  imports: [CommonModule, RouterModule, FormsModule]
})

export class Lektionsauswahl implements OnInit {
  constructor(private router: Router) { }

  private beginnerHost = inject(BeginnerCourseService);
  private advancedHost = inject(AdvancedCourseService);
  protected snackbarVisible = false;

  ngOnInit(): void {
    // Sicherstellen, dass die Daten geladen sind, um den Fortschritt anzuzeigen
    this.beginnerHost.loadTasks();
    this.advancedHost.loadTasks();
  }

  // Sobald das auf einen Button geklickt wird "navigateTo('/..')" aufgerufen, der die Route schon bereitstellt
  navigateTo(route: string) {
    this.router.navigate([route]);
  }

  calculateProgressForBeginner() {
    return this.beginnerHost.calculateProgress();
  }

  calculateProgressForAdvanced() {
    return this.advancedHost.calculateProgress();
  }

  calculateMax() {
    return this.beginnerHost.calculateMax();
  }

  calculateMaxForAdvanced() {
    return this.advancedHost.calculateMax();
  }

  anfaenger_checked = false;
  fortgeschritten_checked = false;
  experte_checked = false;
  testkurse_checked = false;

  singleChoice_checked = false;
  multipleChoice_checked = false;
  satzbau_checked = false;
  freitext_checked = false;

  allDifficultiesUnchecked(){
    return !this.anfaenger_checked && !this.fortgeschritten_checked && !this.experte_checked && !this.testkurse_checked;
  }

  allTasktypesUnchecked(){
    return !this.singleChoice_checked && !this.multipleChoice_checked && !this.satzbau_checked && !this.freitext_checked;
  }

  showSnackbar() {
    {
      this.snackbarVisible = true;
      setTimeout(() => this.snackbarVisible = false, 2000);
    }
  }
}
