import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { RouterModule } from '@angular/router';

@Component({
    selector: 'app-not-implemented',
    standalone: true,
    imports: [CommonModule, RouterModule],
    templateUrl: './not-implemented.html',
    styleUrl: './not-implemented.css'
})
export class NotImplementedComponent { }
