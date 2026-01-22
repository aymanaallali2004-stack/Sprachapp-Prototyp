// Importiert grundlegende Angular-Funktionen
import { Component, inject, OnInit } from '@angular/core';
// Router wird für Navigation benötigt
// RouterModule ermöglicht routerLink, routerLinkActive usw.
import { Router, RouterModule, ActivatedRoute } from '@angular/router';
// CommonModule enthält Direktiven wie *ngIf, *ngFor usw.
import { AuthService } from '../auth/auth.service';
import { CommonModule } from '@angular/common';
import { BeginnerCourseService } from '../beginnerCourse/beginner-course.service';

@Component({
  standalone: true,
  selector: 'app-lektionsauswahl',
  templateUrl: './lektionsauswahl.html',
  styleUrls: ['./lektionsauswahl.css'],
  imports: [CommonModule, RouterModule]
})
export class Lektionsauswahl implements OnInit {
  selectedLanguage: string = 'English';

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
  }
  private host = inject(BeginnerCourseService);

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
    return this.host.calculateProgress();
  }

  calculateMax() {
    return this.host.calculateMax();
  }
}
