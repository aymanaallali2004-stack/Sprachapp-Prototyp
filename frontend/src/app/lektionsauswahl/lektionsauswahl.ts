import { Component, inject, OnInit } from '@angular/core';
// Router wird für Navigation benötigt
import { Router } from '@angular/router';
// RouterModule ermöglicht routerLink, routerLinkActive usw.
import { RouterModule } from '@angular/router';
// CommonModule enthält Direktiven wie *ngIf, *ngFor usw.
import { CommonModule } from '@angular/common';
import { BeginnerCourseService } from '../beginnerCourse/beginner-course.service';
import { AdvancedCourseService } from '../advancedCourse/advanced-course.service';

@Component({
  standalone: true,
  selector: 'app-lektionsauswahl',
  templateUrl: './lektionsauswahl.html',
  styleUrls: ['./lektionsauswahl.css'],
  imports: [CommonModule, RouterModule]
})
export class Lektionsauswahl implements OnInit {
  constructor(private router: Router) { }

  private beginnerHost = inject(BeginnerCourseService);
  private advancedHost = inject(AdvancedCourseService);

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
}
