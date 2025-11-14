import { Routes } from '@angular/router';
import { Profile } from './profil/profile';

export const routes: Routes = [
  { path: 'profile', component: Profile },                 // /profile zeigt Profilseite
  { path: '', redirectTo: 'profile', pathMatch: 'full' }, // / -> /profile
  { path: '**', redirectTo: 'profile' }                   // alle unbekannten Routen zu /profile
];
