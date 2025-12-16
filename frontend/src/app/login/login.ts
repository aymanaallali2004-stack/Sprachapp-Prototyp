import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule, NgForm } from '@angular/forms';
import { HttpClient, HttpClientModule } from '@angular/common/http';
import { Router, RouterLink } from '@angular/router';
import { AuthService } from '../auth/auth.service';

@Component({
  selector: 'app-login',
  standalone: true,
  imports: [CommonModule, FormsModule, HttpClientModule, RouterLink],
  templateUrl: './login.html',
  styleUrl: './login.css',
})
export class Login {
  // Loading-State für Button/Spinner
  loading = false;

  // HttpClient für Backend-Request, Router für Weiterleitung nach Login
  constructor(private http: HttpClient, private router: Router) {}

    snackbarVisible = false;
    snackbarMessage = '';

  // wird beim Absenden des Login-Formulars aufgerufen
  onSubmit(form: NgForm) {
    // 1) Formular ungültig? -> Felder markieren & abbrechen
    if (form.invalid) {
      form.control.markAllAsTouched();
      alert('Please enter username and password.');
      return;
    }

    if (this.loading) {
      return;
    }

    // 2) Login-Daten aus dem Formular auslesen
    const { username, password } = form.value;

    this.loading = true;
    this.http
      .post(
        'http://localhost:8080/api/auth/login',
        { username, password },
        { observe: 'response', responseType: 'text' as 'json' }
      )
      .subscribe({
        next: (res) => {
          this.loading = false;
          // 4) Erfolgreicher Login -> Meldung & Weiterleitung zur Homepage
          if (res.status === 200) {
            this.snackbarMessage = "Login erfolgreich!";
            this.snackbarVisible = true;

            setTimeout(() => {
              this.snackbarVisible = false;
                 form.resetForm();
                 this.router.navigate(['/homepage']);
                }, 2000);
              }
            },
        error: (err) => {
          this.loading = false;
          // 5) Fehlerfall -> Fehlermeldung (vom Backend oder Fallback) anzeigen
          const msg =
            typeof err.error === 'string'
              ? err.error
              : err.error?.message || 'Login failed';
          alert(msg);
        },
      });
  }
}
