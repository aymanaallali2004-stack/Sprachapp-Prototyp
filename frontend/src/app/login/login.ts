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

  constructor(private authService: AuthService, private router: Router) {}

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
    
    // 3) Login über AuthService
    this.authService.login(username, password).subscribe({
      next: (res) => {
        this.loading = false;
        // 4) Erfolgreicher Login -> Meldung & Weiterleitung zur Homepage
        this.snackbarMessage = "Login erfolgreich!";
        this.snackbarVisible = true;

        setTimeout(() => {
          this.snackbarVisible = false;
          form.resetForm();
          this.router.navigate(['/homepage']);
        }, 1000);
      },
      error: (err) => {
        this.loading = false;
        // 5) Fehlerfall -> Fehlermeldung anzeigen
        const msg =
          typeof err.error === 'string'
            ? err.error
            : err.error?.message || 'Login failed';
        alert(msg);
      },
    });
  }
}
