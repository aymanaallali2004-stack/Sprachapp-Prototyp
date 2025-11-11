import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule, NgForm } from '@angular/forms';
import { HttpClient, HttpClientModule } from '@angular/common/http';

@Component({
  selector: 'app-register',
  standalone: true,
  imports: [CommonModule, FormsModule, HttpClientModule],
  templateUrl: './register.html',
  styleUrl: './register.css',
})
export class Register {
  constructor(private http: HttpClient) {}

  onSubmit(form: NgForm) {
    const { firstName, lastName, username, password, confirmPassword } = form.value;

    // einfache Passwort-Prüfung im Frontend
    if (password !== confirmPassword) {
      alert('Passwords do not match.');
      return;
    }

    const body = { firstName, lastName, username, password };

    this.http
      .post('http://localhost:8080/api/auth/register', body, {
        observe: 'response',
        responseType: 'text' as 'json', // Backend schickt nur Text/leer zurück
      })
      .subscribe({
        next: (res) => {
          if (res.status === 201 || res.status === 200) {
            alert('Registration successful!');
            form.resetForm();
          }
        },
        error: (err) => {
          const msg =
            typeof err.error === 'string'
              ? err.error
              : err.error?.message || 'Unknown error';
          alert('Error: ' + msg);
        },
      });
  }
}
