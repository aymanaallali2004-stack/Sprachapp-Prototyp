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
import {Satzbau} from './Aufgabentypen/satzbau/satzbau';
import {Shop} from './shop/shop';
import { NotImplementedComponent } from './not-implemented/not-implemented';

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
  { path: 'multipleChoice', component: VokabularMc, data: { language: 'English' } },
  { path: 'fr-multipleChoice', component: VokabularMc, data: { language: 'French' } },
  // Dialog-Lernen (geschützt)
  { path: 'dialogLearning', component: DialogLearning, canActivate: [authGuard] },
  // Profil (geschützt)
  { path: 'profile', component: Profile, canActivate: [authGuard] },  // /profile zeigt Profilseite
  // Für das Einsehen von Vokabeln
  { path: 'learnedWords', component: LearnedWords },
  // Für die Lektionsauswahl
  { path: 'lektionsauswahl', component: Lektionsauswahl, canActivate: [authGuard], data: { language: 'English' } },
  { path: 'fr-lektionsauswahl', component: Lektionsauswahl, canActivate: [authGuard], data: { language: 'French' } },
  //Satzbau (geschützt)
  { path: 'satzbau', component: Satzbau, canActivate: [authGuard], data: { language: 'English' } },
  { path: 'fr-satzbau', component: Satzbau, canActivate: [authGuard], data: { language: 'French' } },
  //Single Choice
  { path: 'single-choice', component: SingleChoice, canActivate: [authGuard], data: { language: 'English' } },
  { path: 'fr-single-choice', component: SingleChoice, canActivate: [authGuard], data: { language: 'French' } },
  // Aufgaben werden geladen
  { path: 'aufgaben', loadComponent: () => import('./beginnerCourse/beginnercourse-host').then(m => m.BeginnerCourseHost), canActivate: [authGuard], data: { language: 'English' } },
  { path: 'fr-aufgaben', loadComponent: () => import('./beginnerCourse/beginnercourse-host').then(m => m.BeginnerCourseHost), canActivate: [authGuard], data: { language: 'French' } },
  // Beginner Course Alias (for clearer linking)
  { path: 'beginner-course', loadComponent: () => import('./beginnerCourse/beginnercourse-host').then(m => m.BeginnerCourseHost), canActivate: [authGuard], data: { language: 'English' } },
  { path: 'fr-beginner-course', loadComponent: () => import('./beginnerCourse/beginnercourse-host').then(m => m.BeginnerCourseHost), canActivate: [authGuard], data: { language: 'French' } },
  // Advanced Course
  { path: 'advanced-course', loadComponent: () => import('./advancedCourse/advanced-course-host').then(m => m.AdvancedCourseHost), canActivate: [authGuard], data: { language: 'English' } },
  { path: 'fr-advanced-course', loadComponent: () => import('./advancedCourse/advanced-course-host').then(m => m.AdvancedCourseHost), canActivate: [authGuard], data: { language: 'French' } },
  // Einzelaufgaben Host (Freitext, MC Test)
  { path: 'einzelaufgaben', loadComponent: () => import('./einzel-aufgabenservice/aufgabenhost').then(m => m.AufgabenHostComponent), canActivate: [authGuard], data: { language: 'English' } },
  { path: 'fr-einzelaufgaben', loadComponent: () => import('./einzel-aufgabenservice/aufgabenhost').then(m => m.AufgabenHostComponent), canActivate: [authGuard], data: { language: 'French' } },
  // Rangliste (geschützt)
  { path: 'leaderboard', component: Leaderboard, canActivate: [authGuard] },
  // Shop
  { path: 'shop', component: Shop, canActivate: [authGuard]},
  // Fallback
  { path: 'not-implemented', component: NotImplementedComponent },
  { path: 'fr-not-implemented', component: NotImplementedComponent },
  { path: '**', redirectTo: '' },
];
