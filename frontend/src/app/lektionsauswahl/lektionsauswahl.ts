// Importiert grundlegende Angular-Funktionen
import { Component, inject, OnInit } from '@angular/core';
// Router wird für Navigation benötigt
import { Router, ActivatedRoute } from '@angular/router';
// RouterModule ermöglicht routerLink, routerLinkActive usw.
import { RouterModule } from '@angular/router';
// CommonModule enthält Direktiven wie *ngIf, *ngFor usw.
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { BeginnerCourseService } from '../beginnerCourse/beginner-course.service';
import { AuthService } from '../auth/auth.service';
import { AdvancedCourseService } from '../advancedCourse/advanced-course.service';

@Component({
  standalone: true,
  selector: 'app-lektionsauswahl',
  templateUrl: './lektionsauswahl.html',
  styleUrls: ['./lektionsauswahl.css'],
  imports: [CommonModule, RouterModule, FormsModule]
})

export class Lektionsauswahl implements OnInit {
  selectedLanguage: string = 'English';
  private beginnerHost = inject(BeginnerCourseService);
  private advancedHost = inject(AdvancedCourseService);

  constructor(private router: Router, private authService: AuthService, private route: ActivatedRoute) {
  }

  ngOnInit(): void {
    // Prioritize route data
    const routeLang = this.route.snapshot.data['language'];
    if (routeLang) {
      this.selectedLanguage = routeLang;
      localStorage.setItem('selectedLanguage', routeLang);
    } else {
      // Fallback
      this.selectedLanguage = localStorage.getItem('selectedLanguage') || 'English';
    }

    // Sicherstellen, dass die Daten geladen sind, um den Fortschritt anzuzeigen
    this.beginnerHost.loadTasks();
    this.advancedHost.loadTasks();
  }


  navigateTo(route: string, language: string = 'English') {
    // Determine the effective language (use argument if provided, otherwise current selection)
    // Note: language arg default is 'English' but we really want to check our current state if not explicitly switching.
    // However, the signature implies we might be switching language.
    // Actually, existing usage in HTML is navigateTo('/route'). Language arg is default English?
    // Let's rely on selectedLanguage if the arg matches default or is not provided?
    // Wait, the original method had language arg.
    // Let's stick to using this.selectedLanguage which is set by route data or localstorage.

    // Save language just in case
    localStorage.setItem('selectedLanguage', this.selectedLanguage);

    // Cache leeren
    const userId = this.authService.getUserId();
    if (userId) {
      localStorage.removeItem(`quiz_state_user_${userId}`);
    } else {
      localStorage.removeItem('quiz_state_guest');
    }

    let targetRoute = route;

    // Handle French routing prefix
    if (this.selectedLanguage === 'French') {
      // Assuming route comes in as '/route', we want '/fr-route'
      // Only modify if it doesn't already start with /fr- (just in case)
      if (route.startsWith('/')) {
        if (!route.startsWith('/fr-')) {
          targetRoute = '/fr-' + route.substring(1);
        }
      } else {
        if (!route.startsWith('fr-')) {
          targetRoute = 'fr-' + route;
        }
      }
    }

    this.router.navigate([targetRoute]);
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

  allDifficultiesUnchecked() {
    return !this.anfaenger_checked && !this.fortgeschritten_checked && !this.experte_checked && !this.testkurse_checked;
  }

  allTasktypesUnchecked() {
    return !this.singleChoice_checked && !this.multipleChoice_checked && !this.satzbau_checked && !this.freitext_checked;
  }
}
