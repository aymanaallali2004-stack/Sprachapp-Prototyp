import { Routes } from '@angular/router';
import { Register } from './register/register';
import { HomePage } from './home-page/home-page';
import { VokabularMc } from './Aufgabentypen/vokabular-mc/vokabular-mc';
import { DialogLearning } from './Aufgabentypen/dialog-learning/dialog-learning';
import { Profile } from './profile/profile';
import { authGuard } from './auth/auth.guard';
import { Login } from './login/login';
import { Lektionsauswahl } from './lektionsauswahl/lektionsauswahl';
import { LearnedWords } from './home-page/learnedWords/learnedWords';
import { SingleChoice } from './Aufgabentypen/single-choice/single-choice';
import { Leaderboard } from './leaderboard/leaderboard';
import { Satzbau } from './Aufgabentypen/satzbau/satzbau';

export const routes: Routes = [
  // Startseite → Redirect zu /auth/register
  { path: '', redirectTo: 'auth/register', pathMatch: 'full' },
  // eigene Route für Register (link)
  { path: 'auth/register', component: Register },
  // eigene Route für Login (link)
  { path: 'auth/login', component: Login },
  // Startseite (geschützt)
  { path: 'homepage', component: HomePage },
  // Multiple-Choice-Link (geschützt)
  { path: 'multipleChoice', component: VokabularMc },
  // Dialog-Lernen (geschützt)
  { path: 'dialogLearning', component: DialogLearning, canActivate: [authGuard] },
  // Profil (geschützt)
  { path: 'profile', component: Profile, canActivate: [authGuard] },  // /profile zeigt Profilseite
  // Für das Einsehen von Vokabeln
  { path: 'learnedWords', component: LearnedWords },
  // Für die Lektionsauswahl
  { path: 'lektionsauswahl', component: Lektionsauswahl, canActivate: [authGuard] },
  //Satzbau (geschützt)
  { path: 'satzbau', component: Satzbau, canActivate: [authGuard] },
  //Single Choice
  { path: 'single-choice', component: SingleChoice, canActivate: [authGuard] },
  // Aufgaben werden geladen
  { path: 'beginner-course', loadComponent: () => import('./beginnerCourse/beginnercourse-host').then(m => m.BeginnerCourseHost), canActivate: [authGuard] },
  // Advanced Course Aufgaben
  { path: 'advanced-course', loadComponent: () => import('./advancedCourse/advanced-course-host').then(m => m.AdvancedCourseHost), canActivate: [authGuard] },
  { path: 'aufgaben', loadComponent: () => import('./beginnerCourse/beginnercourse-host').then(m => m.BeginnerCourseHost), canActivate: [authGuard]},
  { path: 'single-choice', loadComponent: () => import('./beginnerCourse/beginnercourse-host').then(m => m.BeginnerCourseHost), canActivate: [authGuard]},
  // Rangliste (geschützt)
  { path: 'leaderboard', component: Leaderboard, canActivate: [authGuard] },

  // Fallback
  { path: '**', redirectTo: '' },
];
