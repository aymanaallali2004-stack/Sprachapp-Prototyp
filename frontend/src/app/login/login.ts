import { Component, OnDestroy } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule, NgForm } from '@angular/forms';
import { Router, RouterLink } from '@angular/router';
import { AuthService } from '../auth/auth.service';

@Component({
  selector: 'app-login',
  standalone: true,
  // Wichtig: KEIN HttpClientModule hier importieren, sonst kann der Auth-Interceptor umgangen werden
  imports: [CommonModule, FormsModule, RouterLink],
  templateUrl: './login.html',
  styleUrl: './login.css',
})
export class Login implements OnDestroy {
  // Loading-State für Button/Spinner
  loading = false;

  // Snackbar (wird im Template benutzt)
  snackbarVisible = false;
  snackbarMessage = '';

  // kleine interne Hilfe, um Timer aufzuräumen
  private snackbarTimer?: number;

  constructor(private authService: AuthService, private router: Router) {}

  ngOnDestroy(): void {
    if (this.snackbarTimer) {
      window.clearTimeout(this.snackbarTimer);
    }
  }

  // wird beim Absenden des Login-Formulars aufgerufen
  onSubmit(form: NgForm) {
    // Formular ungültig? -> Felder markieren & abbrechen
    if (form.invalid) {
      form.control.markAllAsTouched();
      this.showSnackbar('Bitte Benutzername und Passwort eingeben.');
      return;
    }

    if (this.loading) {
      return;
    }

    const { username, password } = form.value;

    this.loading = true;

    this.authService.login(username, password).subscribe({
      next: () => {
        this.loading = false;
        this.showSnackbar('Login erfolgreich!');
        this.router.navigate(['/homepage']);
      },
      error: (err) => {
        this.loading = false;
        const msg =
          typeof err?.error === 'string'
            ? err.error
            : err?.error?.message || err?.error?.detail || 'Login fehlgeschlagen.';
        this.showSnackbar(msg);
      },
    });
  }

  // wird ggf. im Template benutzt (z.B. X Button)
  closeSnackbar(): void {
    this.snackbarVisible = false;
  }

  private showSnackbar(message: string): void {
    this.snackbarMessage = message;
    this.snackbarVisible = true;

    if (this.snackbarTimer) {
      window.clearTimeout(this.snackbarTimer);
    }

    // nach 3 Sekunden ausblenden
    this.snackbarTimer = window.setTimeout(() => {
      this.snackbarVisible = false;
    }, 3000);
  }
}
