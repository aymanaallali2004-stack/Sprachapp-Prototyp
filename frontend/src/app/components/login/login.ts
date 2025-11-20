import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule, NgForm } from '@angular/forms';
import { HttpClient, HttpClientModule } from '@angular/common/http';
import {RouterLink} from '@angular/router';

@Component({
  selector: 'app-login',
  standalone: true,
  imports: [CommonModule, FormsModule, HttpClientModule, RouterLink],
  templateUrl: './login.html',
  styleUrl: './login.css',
})
export class Login {
  loading = false;

  constructor(private http: HttpClient) {}

  onSubmit(form: NgForm) {
    if (form.invalid) {
      form.control.markAllAsTouched();
      alert('Please enter username and password.');
      return;
    }
    const { username, password } = form.value;

    this.loading = true;
    this.http.post('http://localhost:8080/api/auth/login',
      { username, password },
      { observe: 'response', responseType: 'text' as 'json' }
    ).subscribe({
      next: (res) => {
        this.loading = false;
        if (res.status === 200) {
          alert('Login successful!');
          // TODO: später Token speichern & weiterleiten
        }
      },
      error: (err) => {
        this.loading = false;
        const msg = typeof err.error === 'string' ? err.error : (err.error?.message || 'Login failed');
        alert(msg);
      }
    });
  }
}
