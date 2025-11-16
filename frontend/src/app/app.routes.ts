import { RouterModule,Routes } from '@angular/router';
import { Register } from './components/register/register';
import {Login} from './components/login/login';

export const routes: Routes = [

  // eigene Route für Register (link)
  { path: 'auth/register', component: Register },
  { path: 'auth/login', component: Login }
];
