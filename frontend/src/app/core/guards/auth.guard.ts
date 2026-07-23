import { CanActivateFn, Router } from '@angular/router';
import { inject } from '@angular/core';
import { AuthService } from '../services/auth';

// SweetAlert2 global
declare const Swal: any;

export const authGuard: CanActivateFn = () => {
  const authService = inject(AuthService);
  const router = inject(Router);

  if (authService.isAuthenticated()) {
    return true;
  }

  router.navigate(['/login']);
  return false;
};

export const adminGuard: CanActivateFn = () => {
  const authService = inject(AuthService);
  const router = inject(Router);

  if (authService.hasRole('ADMIN')) {
    return true;
  }

  Swal.fire({
    icon: 'error',
    title: 'Acceso Denegado',
    text: 'No tienes permisos para acceder a esta sección',
    background: '#1c2333',
    color: '#e6edf3',
    confirmButtonColor: '#f85149'
  });

  router.navigate(['/dashboard']);
  return false;
};

/**
 * Guard factory: permite el acceso solo a los roles indicados.
 * Uso: canActivate: [rolesGuard(['ADMIN', 'RECEPCIONISTA'])]
 */
export const rolesGuard = (rolesPermitidos: string[]): CanActivateFn => {
  return () => {
    const authService = inject(AuthService);
    const router = inject(Router);

    const user = authService.getUser();
    if (user && rolesPermitidos.includes(user.rol)) {
      return true;
    }

    Swal.fire({
      icon: 'error',
      title: 'Acceso Denegado',
      text: 'No tienes permisos para acceder a esta sección',
      background: '#1c2333',
      color: '#e6edf3',
      confirmButtonColor: '#f85149',
    });

    router.navigate(['/dashboard']);
    return false;
  };
};