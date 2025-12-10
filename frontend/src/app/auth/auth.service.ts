import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable, tap } from 'rxjs';
import { Router } from '@angular/router';

export interface AuthResponse {
  token: string;
  expiresAt: string;
  userId: number;
  username: string;
  firstName: string;
  lastName: string;
}

@Injectable({
  providedIn: 'root',
})
export class AuthService {
  private readonly TOKEN_KEY = 'sep_auth_token';
  private readonly USERNAME_KEY = 'sep_auth_username';

  constructor(private http: HttpClient, private router: Router) {}

  login(username: string, password: string): Observable<AuthResponse> {
    return this.http
      .post<AuthResponse>('http://localhost:8080/api/auth/login', {
        username,
        password,
      })
      .pipe(
        tap((res) => {
          // Token & User-Info im Storage speichern
          localStorage.setItem(this.TOKEN_KEY, res.token);
          localStorage.setItem(this.USERNAME_KEY, res.username);
        })
      );
  }

  logout(alsoBackend: boolean = true): void {
    const token = this.getToken();

    if (alsoBackend && token) {
      this.http
        .post(
          'http://localhost:8080/api/auth/logout',
          {},
          { headers: { 'X-Auth-Token': token } }
        )
        .subscribe({
          next: () => {},
          error: () => {},
        });
    }

    this.clearAuth();
    this.router.navigate(['/auth/login']);
  }

  clearAuth(): void {
    localStorage.removeItem(this.TOKEN_KEY);
    localStorage.removeItem(this.USERNAME_KEY);
  }

  getToken(): string | null {
    return localStorage.getItem(this.TOKEN_KEY);
  }

  isLoggedIn(): boolean {
    return !!this.getToken();
  }

  getUserName(): string | null {
    return localStorage.getItem(this.USERNAME_KEY);
  }

  // Wird von Interceptor bei 401/403 aufgerufen
  handleAuthError(): void {
    this.clearAuth();
    this.router.navigate(['/auth/login']);
  }
}
