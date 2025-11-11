import { Component, signal } from '@angular/core';
import { RouterOutlet } from '@angular/router';
import { Register } from './components/register/register';

@Component({
  selector: 'app-root',
  standalone: true,                    // <--- wichtig
  imports: [RouterOutlet, Register],
  templateUrl: './app.html',
  styleUrl: './app.css',
})
export class App {
  protected readonly title = signal('sep');
}
