import { Routes } from '@angular/router';
import { Register } from './components/register/register';
import { HomePage } from './home-page/home-page';

export const routes: Routes = [
  // Startseite → Redirect zu /auth/register
  { path: '', redirectTo: 'auth/register', pathMatch: 'full' },
  // eigene Route für Register (link)
  { path: 'auth/register', component: Register },
  // Startseite
  { path: '', component: HomePage },


  // Fallback
  { path: '**', redirectTo: '' },
];
