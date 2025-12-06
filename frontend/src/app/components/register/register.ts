import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule, NgForm } from '@angular/forms';
import { HttpClient, HttpClientModule } from '@angular/common/http';
import {Router, RouterLink} from '@angular/router'; // ⬅️ NEU


@Component({
  selector: 'app-register',
  standalone: true,
  imports: [CommonModule, FormsModule, HttpClientModule, RouterLink],
  templateUrl: './register.html',
  styleUrl: './register.css',
})
export class Register {
  loading = false;
  snackbarVisible: boolean = false;
  snackbarMessage: string = "";

  // State für Username-Check
  usernameAvailable: boolean | null = null; // null = noch nicht geprüft
  private usernameTimer: any;

  // simple derived flag für password mismatch
  get passwordMismatch(): boolean {
    const p = (this as any)._lastForm?.value?.password;
    const c = (this as any)._lastForm?.value?.confirmPassword;
    return !!p && !!c && p !== c;
  }

  constructor(private http: HttpClient, private router: Router) {}

  // wird bei Eingabe & Blur getriggert (siehe HTML)
  onUsernameInput(value: string) {
    this.usernameAvailable = null; // Reset während geprüft wird
    if (this.usernameTimer) clearTimeout(this.usernameTimer);

    // Leere Eingabe: nichts prüfen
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
              // andere Fehler: nicht blockieren, optional könntest du eine Meldung zeigen
              this.usernameAvailable = null;
            }
          },
        });
    }, 400);
  }

  onSubmit(form: NgForm) {
    // merken, damit das Template passwordMismatch berechnen kann
    (this as any)._lastForm = form;

    // 1) Ungültig? -> alles als "touched" markieren und abbrechen
    if (form.invalid) {
      form.control.markAllAsTouched();
      alert('Please fill out all required fields correctly.');
      return;
    }

    // 2) Password-Mismatch? -> abbrechen
    const { firstName, lastName, username, password, confirmPassword } = form.value;
    if (password !== confirmPassword) {
      alert('Passwords do not match.');
      return;
    }

    // 3) Benutzername bereits vergeben? -> abbrechen
    //    (usernameAvailable === false bedeutet, der Live-Check hat "vergeben" gemeldet)
    if (this.usernameAvailable === false) {
      alert('Der Benutzername ist bereits vergeben.');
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
          this.snackbarMessage = "Benutzer erfolgreich erstellt!";
          this.snackbarVisible = true;

          setTimeout(() => {
            this.snackbarVisible = false;

            form.resetForm();
            this.usernameAvailable = null;

            this.router.navigate(['/homepage']);
          }, 2000);
        }
      },
      error: (err) => {
        this.loading = false;
        const msg = typeof err.error === 'string'
          ? err.error
          : err.error?.message || 'Unknown error';

        alert('Error: ' + msg);
      }
    });
  }
}
