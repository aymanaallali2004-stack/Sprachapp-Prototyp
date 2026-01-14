import { Routes } from '@angular/router';
import { Register } from './register/register';
import { HomePage } from './home-page/home-page';
import { VokabularMc } from './Aufgabentypen/vokabular-mc/vokabular-mc';
import { Profile } from './profile/profile';
import { authGuard } from './auth/auth.guard';
import { Satzbau } from './Aufgabentypen/satzbau/satzbau';
import {Login} from './login/login';
import { Lektionsauswahl } from './lektionsauswahl/lektionsauswahl';
import { LearnedWords } from './home-page/learnedWords/learnedWords';
import { SingleChoice } from './Aufgabentypen/single-choice/single-choice';
import { Leaderboard } from './leaderboard/leaderboard';
import {MultipleChoice} from './Aufgabentypen/multiple-choice/multiple-choice';

export const routes: Routes = [
  // Startseite → Redirect zu /auth/register
  { path: '', redirectTo: 'auth/register', pathMatch: 'full' },
  // eigene Route für Register (link)
  { path: 'auth/register', component: Register },
  // eigene Route für Login (link)
  { path: 'auth/login', component: Login },
  // Startseite (geschützt)
  { path: 'homepage', component: HomePage},
  // Multiple-Choice-Link (geschützt)
  { path: 'multipleChoice' , component: VokabularMc},
  // Profil (geschützt)
  { path: 'profile', component: Profile, canActivate: [authGuard] },  // /profile zeigt Profilseite

  //Für das Einsehen von Vokabeln
  {path: 'learnedWords', component: LearnedWords},
  //Für die Lektionsauswahl
  { path: 'lektionsauswahl', component: Lektionsauswahl, canActivate: [authGuard]},
  //Satzbau (geschützt)
  { path: 'satzbau' , component: Satzbau, canActivate: [authGuard]},
  //Single Choice
  { path: 'single-choice', component: SingleChoice, canActivate: [authGuard]},
  { path: 'multiple-choice', component: MultipleChoice, canActivate: [authGuard]},
  // Aufgaben werden geladen
  { path: 'aufgaben', loadComponent: () => import('./aufgabenservice/aufgabenhost').then(m => m.AufgabenHostComponent), canActivate: [authGuard]},
  { path: 'single-choice', component: SingleChoice, canActivate: [authGuard] },
  // Rangliste (geschützt)
  { path: 'leaderboard', component: Leaderboard, canActivate: [authGuard] },
  // Fallback
  { path: '**', redirectTo: '' },
];
