import { Routes } from '@angular/router';
import { Register } from './components/register/register';
import { HomePage } from './home-page/home-page';
import { VokabularMc} from './Aufgabentypen/vokabular-mc/vokabular-mc';
import { Profile } from './profil/profile';
import {Login} from './components/login/login';
import { authGuard } from './auth/auth.guard';
import { Satzbau } from './Aufgabentypen/satzbau/satzbau';

export const routes: Routes = [
  // Startseite → Redirect zu /auth/register
  { path: '', redirectTo: 'auth/register', pathMatch: 'full' },
  // eigene Route für Register (link)
  { path: 'auth/register', component: Register },
  // eigene Route für Login (link)
  { path: 'auth/login', component: Login },
  // Startseite (geschützt)
  { path: 'homepage', component: HomePage, canActivate: [authGuard] },
  // Multiple-Choice-Link (geschützt)
  { path: 'multipleChoice' , component: VokabularMc, canActivate: [authGuard]},
  // Profil (geschützt)
  { path: 'profile', component: Profile, canActivate: [authGuard] },  // /profile zeigt Profilseite
  //Satzbau (geschützt)
    { path: 'satzbau' , component: Satzbau, canActivate: [authGuard]},
  // Fallback
  { path: '**', redirectTo: '' },
];
