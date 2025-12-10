import { inject } from '@angular/core';
import { CanActivateFn, Router } from '@angular/router';
import { AuthService } from './auth.service';

// Guard schützt Routen im Frontend (nur aufrufbar, wenn eingeloggt)
export const authGuard: CanActivateFn = (route, state) => {
  const auth = inject(AuthService);
  const router = inject(Router);

  if (auth.isLoggedIn()) {
    return true;
  }

  router.navigate(['/auth/login'], {
    queryParams: { redirectTo: state.url },
  });
  return false;
};
