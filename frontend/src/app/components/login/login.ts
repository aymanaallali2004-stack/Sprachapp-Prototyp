import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule, NgForm } from '@angular/forms';
import { Router, RouterLink } from '@angular/router';
import { AuthService } from '../../auth/auth.service';

@Component({
  selector: 'app-login',
  standalone: true,
  imports: [CommonModule, FormsModule, RouterLink],
  templateUrl: './login.html',
  styleUrl: './login.css',
})
export class Login {
  // Loading-State für Button/Spinner
  loading = false;

  // HttpClient für Backend-Request, Router für Weiterleitung nach Login
  constructor(private authService: AuthService, private router: Router) {}

  errorMessage = '';

  formData = {
    username: '',
    password: '',
  };

  // wird beim Absenden des Login-Formulars aufgerufen
  onSubmit(form: NgForm) {
    // 1) Formular ungültig? -> Felder markieren & abbrechen
    if (form.invalid || this.loading) {
      return;
    }

    this.errorMessage = '';
    this.loading = true;

    // 2) Login-Daten aus dem Formular auslesen
    // vorher: const { username, password } = this.formData;
    const { username, password } = form.value;

    // 3) Login-Request an Backend schicken
    this.authService.login(username, password).subscribe({
      next: () => {
        this.loading = false;
        // 4) Erfolgreicher Login -> Meldung & Weiterleitung zur Homepage
        //später Token speichern (wird im AuthService erledigt)
        this.router.navigate(['/profile']);
      },
      error: (err) => {
        this.loading = false;
        // 5) Fehlerfall -> Fehlermeldung (vom Backend oder Fallback) anzeigen
        const msg =
          typeof err.error === 'string'
            ? err.error
            : err.error?.message || 'Login failed';
        this.errorMessage = msg;
        // optional zusätzlich:
        // alert(msg);
      },
    });
  }
}
