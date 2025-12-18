import { Component, OnDestroy } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule, NgForm } from '@angular/forms';
import { HttpClient } from '@angular/common/http';
import { Router, RouterLink } from '@angular/router';

@Component({
  selector: 'app-register',
  standalone: true,
  // Wichtig: KEIN HttpClientModule hier, HttpClient kommt global (damit Interceptors sauber greifen)
  imports: [CommonModule, FormsModule, RouterLink],
  templateUrl: './register.html',
  styleUrl: './register.css',
})
export class Register implements OnDestroy {
  loading = false;

  // Snackbar (wird im Template benutzt)
  snackbarVisible = false;
  snackbarMessage = '';

  private snackbarTimer?: number;

  // State für Username-Check
  usernameAvailable: boolean | null = null; // null = noch nicht geprüft
  private usernameTimer: any;

  constructor(private http: HttpClient, private router: Router) {}

  ngOnDestroy(): void {
    if (this.snackbarTimer) {
      window.clearTimeout(this.snackbarTimer);
    }
    if (this.usernameTimer) {
      clearTimeout(this.usernameTimer);
    }
  }

  // wird bei Eingabe & Blur getriggert (siehe HTML)
  onUsernameInput(value: string) {
    this.usernameAvailable = null; // Reset während geprüft wird
    if (this.usernameTimer) clearTimeout(this.usernameTimer);

    const v = (value || '').trim();
    if (v.length < 3) return;

    // debounce 400ms
    this.usernameTimer = setTimeout(() => {
      this.http
        .get('http://localhost:8080/api/auth/check-username', {
          params: { username: v },
          observe: 'response',
          responseType: 'text' as 'json',
        })
        .subscribe({
          next: (res) => {
            // 200 = available
            this.usernameAvailable = res.status === 200;
          },
          error: (err) => {
            // 409 = taken
            if (err.status === 409) {
              this.usernameAvailable = false;
            } else {
              this.usernameAvailable = null;
            }
          },
        });
    }, 400);
  }

  onSubmit(form: NgForm) {
    if (form.invalid) {
      form.control.markAllAsTouched();
      this.showSnackbar('Bitte alle Felder korrekt ausfüllen.');
      return;
    }

    const { firstName, lastName, username, password, confirmPassword } = form.value;

    if (password !== confirmPassword) {
      this.showSnackbar('Passwörter stimmen nicht überein.');
      return;
    }

    if (this.usernameAvailable === false) {
      this.showSnackbar('Der Benutzername ist bereits vergeben.');
      return;
    }

    const body = { firstName, lastName, username, password };

    this.loading = true;
    this.http
      .post('http://localhost:8080/api/auth/register', body, {
        observe: 'response',
        responseType: 'text' as 'json',
      })
      .subscribe({
        next: (res) => {
          this.loading = false;
          if (res.status === 201 || res.status === 200) {
            this.showSnackbar('Registrierung erfolgreich!');
            form.resetForm();
            this.usernameAvailable = null;
            this.router.navigate(['/homepage']);
          }
        },
        error: (err) => {
          this.loading = false;
          const msg =
            typeof err?.error === 'string'
              ? err.error
              : err?.error?.message || err?.error?.detail || 'Registrierung fehlgeschlagen.';
          this.showSnackbar(msg);
        },
      });
  }

  closeSnackbar(): void {
    this.snackbarVisible = false;
  }

  private showSnackbar(message: string): void {
    this.snackbarMessage = message;
    this.snackbarVisible = true;

    if (this.snackbarTimer) {
      window.clearTimeout(this.snackbarTimer);
    }

    this.snackbarTimer = window.setTimeout(() => {
      this.snackbarVisible = false;
    }, 3000);
  }
}
