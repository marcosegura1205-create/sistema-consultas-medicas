import { Component, inject, Input } from '@angular/core';
import { Router, RouterLink, RouterLinkActive } from '@angular/router';
import { AuthService } from '../../../core/services/auth';

@Component({
  selector: 'app-sidebar',
  standalone: true,
  imports: [RouterLink, RouterLinkActive],
  templateUrl: './sidebar.html',
  styleUrl: './sidebar.scss',
})
export class Sidebar {
  private authService = inject(AuthService);
  private router = inject(Router);

  @Input() open = false;

  menuItems = [
    {
      path: '/dashboard',
      icon: '📊',
      label: 'Dashboard',
      roles: ['ADMIN', 'RECEPCIONISTA', 'MEDICO'],
    },
    {
      path: '/citas',
      icon: '📅',
      label: 'Citas',
      roles: ['ADMIN', 'RECEPCIONISTA', 'MEDICO'],
    },
    {
      path: '/pagos',
      icon: '💳',
      label: 'Pagos',
      roles: ['ADMIN', 'RECEPCIONISTA', 'MEDICO'],
    },
    {
      path: '/pacientes',
      icon: '👥',
      label: 'Pacientes',
      roles: ['ADMIN', 'RECEPCIONISTA', 'MEDICO'],
    },
    {
      path: '/medicos',
      icon: '👨‍⚕️',
      label: 'Médicos',
      roles: ['ADMIN', 'RECEPCIONISTA'],
    },
    { path: '/usuarios', icon: '🧑‍💼', label: 'Usuarios', roles: ['ADMIN'] },
  ];

  getFilteredMenuItems() {
    const user = this.getUser();
    const userRole = user?.rol;
    if (!userRole) return [];

    return this.menuItems.filter((item) => item.roles?.includes(userRole));
  }

  getUser() {
    return this.authService.getUser();
  }

  getUserInitials(): string {
    const username = this.getUser()?.username;
    if (!username) return '?';
    return username.charAt(0).toUpperCase();
  }

  logout() {
    this.authService.logout();
    this.router.navigate(['/login']);
  }
}
