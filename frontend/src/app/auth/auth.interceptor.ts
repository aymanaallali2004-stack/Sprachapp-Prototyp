import { HttpErrorResponse, HttpInterceptorFn } from '@angular/common/http';
import { inject } from '@angular/core';
import { AuthService } from './auth.service';
import { catchError } from 'rxjs/operators';
import { throwError } from 'rxjs';

// Interceptor hängt das Token an alle Backend-Requests und reagiert auf 401/403
export const authInterceptor: HttpInterceptorFn = (req, next) => {
  const authService = inject(AuthService);
  const token = authService.getToken();

  let authReq = req;

  // nur für Backend-URL das Token mitsenden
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
        // abgelaufenes / ungültiges Token → User ausloggen
        authService.handleAuthError();
      }
      return throwError(() => err);
    })
  );
};
