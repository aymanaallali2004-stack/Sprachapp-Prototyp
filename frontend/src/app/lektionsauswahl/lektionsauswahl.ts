// Importiert grundlegende Angular-Funktionen
import { Component, HostListener } from '@angular/core';
// RouterModule ermöglicht routerLink, routerLinkActive usw.
import {RouterModule} from '@angular/router';
// CommonModule enthält Direktiven wie *ngIf, *ngFor usw.
import {CommonModule} from '@angular/common';

@Component({
  standalone: true,
  selector: 'app-lektionsauswahl',
  templateUrl: './lektionsauswahl.html',
  styleUrls: ['./lektionsauswahl.css'],
  imports: [CommonModule, RouterModule]
})
export class Lektionsauswahl {}
