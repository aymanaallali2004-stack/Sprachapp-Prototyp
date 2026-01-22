import { inject, Injectable, Injector } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable, tap } from 'rxjs';
import { Router } from '@angular/router';
import { BeginnerCourseService } from '../beginnerCourse/beginner-course.service';
import { AdvancedCourseService } from '../advancedCourse/advanced-course.service';

// muss zu AuthResponse im Backend passen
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

  constructor(private http: HttpClient, private router: Router) { }

  //Wegen der zirkulären Dependency
  private injector = inject(Injector);
  // Login an das Backend schicken
  login(username: string, password: string): Observable<AuthResponse> {
    return this.http
      .post<AuthResponse>('http://localhost:8080/api/auth/login', {
        username,
        password,
      })
      .pipe(
        tap((res) => {
          // Token & Username im Browser speichern
          localStorage.setItem(this.TOKEN_KEY, res.token);
          localStorage.setItem(this.USERNAME_KEY, res.username);
          localStorage.setItem('userId', res.userId.toString());

          const beginnerCourseService = this.injector.get(BeginnerCourseService);
          beginnerCourseService.loadTasks();

          const advancedCourseService = this.injector.get(AdvancedCourseService);
          advancedCourseService.loadTasks();

          window.dispatchEvent(new Event('profile-image-updated'));
        })
      );
  }

  logout(alsoBackend: boolean = true): void {
    const token = this.getToken();

    if (alsoBackend && token) {
      // Backend optional informieren (Token invalidieren)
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
    window.dispatchEvent(new Event('profile-image-updated'));
  }

  clearAuth(): void {
    localStorage.removeItem(this.TOKEN_KEY);
    localStorage.removeItem(this.USERNAME_KEY);
    localStorage.removeItem('userId');

    const beginnerCourseService = this.injector.get(BeginnerCourseService);
    beginnerCourseService.resetCompletely()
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

  getUserId(): number | null {
    const id = localStorage.getItem('userId');
    return id ? parseInt(id, 10) : null;
  }

  // Wird vom Interceptor benutzt, wenn 401/403 kommt
  handleAuthError(): void {
    this.clearAuth();
    this.router.navigate(['/auth/login']);
  }
}
