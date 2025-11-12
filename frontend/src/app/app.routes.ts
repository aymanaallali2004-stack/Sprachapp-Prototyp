import { RouterModule,Routes } from '@angular/router';
import { Register } from './components/register/register';

export const routes: Routes = [

  // eigene Route für Register (link)
  { path: 'auth/register', component: Register }
];
