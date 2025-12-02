import { Routes } from '@angular/router';
import { Register } from './components/register/register';
import { HomePage } from './home-page/home-page';
import { VokabularMc} from './Aufgabentypen/vokabular-mc/vokabular-mc';
import { Profile } from './profil/profile';
import {Login} from './components/login/login';
import { Lektionsauswahl } from './lektionsauswahl/lektionsauswahl';

export const routes: Routes = [
  // Startseite → Redirect zu /auth/register
  { path: '', redirectTo: 'auth/register', pathMatch: 'full' },
  // eigene Route für Register (link)
  { path: 'auth/register', component: Register },
  // eigene Route für Register (link)
  { path: 'auth/login', component: Login },
  // Startseite
  { path: 'homepage', component: HomePage },
  // Multiple-Choice-Link
  {path: 'multipleChoice' , component: VokabularMc},
  //Profil
  { path: 'profile', component: Profile },                 // /profile zeigt Profilseite
  // Lektionsauswahl
  { path: 'lektionsauswahl', component: Lektionsauswahl},

  // Fallback
  { path: '**', redirectTo: '' },
];
