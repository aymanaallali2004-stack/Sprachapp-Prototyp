import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule, NgForm } from '@angular/forms';
import { HttpClientModule } from '@angular/common/http';
import { Router, RouterLink } from '@angular/router';
import { AuthService } from '../../auth/auth.service';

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

  // HttpClient ist jetzt in AuthService gekapselt
  constructor(private authService: AuthService, private router: Router) {}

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

    // 3) Login-Request an Backend schicken (über AuthService)
    this.authService.login(username, password).subscribe({
      next: () => {
        this.loading = false;
        // 4) Erfolgreicher Login -> Meldung & Weiterleitung zur Homepage
        alert('Login successful!');
        // nach erfolgreichem Login z.B. auf die Startseite
        this.router.navigate(['/homepage']);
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
