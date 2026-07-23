import { HttpInterceptorFn, HttpErrorResponse } from '@angular/common/http';
import { inject } from '@angular/core';
import { Router } from '@angular/router';
import { AuthService } from '../services/auth';
import { catchError, throwError } from 'rxjs';

// Declara SweetAlert2 como variable global del window
declare const Swal: any;

export const authInterceptor: HttpInterceptorFn = (req, next) => {
  const authService = inject(AuthService);
  const router = inject(Router);
  const token = authService.getToken();

  if (token) {
    const authReq = req.clone({
      setHeaders: { Authorization: `Bearer ${token}` }
    });
    return next(authReq).pipe(
      catchError((error: HttpErrorResponse) => {
        if (error.status === 403) {
          Swal.fire({
            icon: 'error',
            title: 'Acceso Denegado',
            text: error.error?.error || 'No tienes permisos para realizar esta acción',
            background: '#1c2333',
            color: '#e6edf3',
            confirmButtonColor: '#f85149'
          });
        } else if (error.status === 401) {
          authService.logout();
          router.navigate(['/login']);
        }
        return throwError(() => error);
      })
    );
  }

  return next(req).pipe(
    catchError((error: HttpErrorResponse) => {
      if (error.status === 403) {
        Swal.fire({
          icon: 'error',
          title: 'Acceso Denegado',
          text: error.error?.error || 'No tienes permisos para realizar esta acción',
          background: '#1c2333',
          color: '#e6edf3',
          confirmButtonColor: '#f85149'
        });
      } else if (error.status === 401) {
        authService.logout();
        router.navigate(['/login']);
      }
      return throwError(() => error);
    })
  );
};