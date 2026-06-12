import { CanActivateFn, Router } from '@angular/router';
import { inject } from '@angular/core';
import { AuthService } from '../services/auth.service';

export const authGuard: CanActivateFn = (route, state) => {
  const router = inject(Router);
  const authService = inject(AuthService);

  /*
  const token = localStorage.getItem('token');
  if (!token) {
    router.navigate(['/user-login']);
    return false;
  }
  return true;
  */

  if (!authService.isLoggedIn()) {
    authService.logout();
    router.navigate(['/user-login']);
    return false;
  }

  return true;
};
