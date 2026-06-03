import { CanActivateFn, Router } from '@angular/router';
import { inject } from '@angular/core';

export const roleGuard: CanActivateFn = (route, state) => {
  const router = inject(Router);

  const expectedRoles = route.data?.['roles'] as string[];
  const userRole = localStorage.getItem('role');

  if (!userRole) {
    router.navigate(['/user-login']);
    return false;
  }

  if (!expectedRoles.includes(userRole)) {
    router.navigate(['/unauthorized']);
    return false;
  }

  return true;
};
