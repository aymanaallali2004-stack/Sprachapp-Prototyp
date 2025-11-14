import { Routes } from '@angular/router';
import { Profil } from './profil/profil';

export const routes: Routes = [
  { path: 'profil', component: Profil },        // /profil zeigt
  { path: '', redirectTo: 'profil', pathMatch: 'full' }, // / -> /profil
  { path: '**', redirectTo: 'profil' }          // alle unbekannten Routen zu /profil
];
