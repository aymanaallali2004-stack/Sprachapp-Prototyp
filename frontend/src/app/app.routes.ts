import { Routes } from '@angular/router';
import { Register } from './components/register/register';
import { HomePage } from './home-page/home-page';
import { VokabularMc } from './Aufgabentypen/vokabular-mc/vokabular-mc';
import { Profile } from './profil/profile';
import { Login } from './components/login/login';
import { authGuard } from './auth/auth.guard';

export const routes: Routes = [
  // Startseite → Redirect zu /auth/register
  { path: '', redirectTo: 'auth/register', pathMatch: 'full' },

  // Auth
  { path: 'auth/register', component: Register },
  { path: 'auth/login', component: Login },

  // geschützte Seiten
  { path: 'homepage', component: HomePage, canActivate: [authGuard] },
  { path: 'multipleChoice', component: VokabularMc, canActivate: [authGuard] },
  { path: 'profile', component: Profile, canActivate: [authGuard] },

  // Fallback
  { path: '**', redirectTo: '' },
];
