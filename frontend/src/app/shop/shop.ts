import { Component } from '@angular/core';
import { RouterModule, Router } from '@angular/router';
import {CommonModule} from '@angular/common';

@Component({
  selector: 'app-shop',
  imports: [CommonModule, RouterModule],
  templateUrl: './shop.html',
  styleUrl: './shop.css'
})
export class Shop {

  constructor(private router: Router) {
  }

  navigateTo(route: string) {
    this.router.navigate([route]);
  }
}
