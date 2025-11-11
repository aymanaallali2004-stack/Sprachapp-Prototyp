import { RouterModule, Routes, RouterLink } from '@angular/router';
import { VokabularMc} from './Aufgabentypen/vokabular-mc/vokabular-mc';

export const routes: Routes = [
  {path: 'multipleChoice' , component: VokabularMc}

];
