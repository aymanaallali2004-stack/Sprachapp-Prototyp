import { HttpErrorResponse, HttpInterceptorFn } from '@angular/common/http';
import { inject } from '@angular/core';
import { AuthService } from './auth.service';
import { catchError } from 'rxjs/operators';
import { throwError } from 'rxjs';

export const authInterceptor: HttpInterceptorFn = (req, next) => {
  const authService = inject(AuthService);
  const token = authService.getToken();

  let authReq = req;

  // Nur für Backend-URLs den Header setzen
  if (token && req.url.startsWith('http://localhost:8080')) {
    authReq = req.clone({
      setHeaders: {
        'X-Auth-Token': token,
      },
    });
  }

  return next(authReq).pipe(
    catchError((err: HttpErrorResponse) => {
      if (err.status === 401 || err.status === 403) {
        // abgelaufenes / ungültiges Token → ausloggen + zurück zum Login
        authService.handleAuthError();
      }
      return throwError(() => err);
    })
  );
};
