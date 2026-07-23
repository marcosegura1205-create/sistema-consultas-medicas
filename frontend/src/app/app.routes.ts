import { Routes } from '@angular/router';
import { authGuard, adminGuard, rolesGuard } from './core/guards/auth.guard';
import { Layout } from './components/layout/layout';

export const routes: Routes = [
  { path: '', redirectTo: '/login', pathMatch: 'full' },
  {
    path: 'login',
    loadComponent: () =>
      import('./components/login/login').then((m) => m.Login),
  },
  {
    path: '',
    loadComponent: () =>
      import('./components/layout/layout').then((m) => m.Layout),
    canActivate: [authGuard],
    children: [
      {
        path: 'dashboard',
        loadComponent: () =>
          import('./components/dashboard/dashboard').then((m) => m.Dashboard),
      },
      {
        path: 'medicos',
        loadComponent: () =>
          import('./components/medicos/medicos-list/medicos-list').then(
            (m) => m.MedicosList,
          ),
      },
      {
        path: 'medicos/nuevo',
        loadComponent: () =>
          import('./components/medicos/medico-form/medico-form').then(
            (m) => m.MedicoForm,
          ),
        canActivate: [adminGuard],
      },
      {
        path: 'medicos/:id/editar',
        loadComponent: () =>
          import('./components/medicos/medico-form/medico-form').then(
            (m) => m.MedicoForm,
          ),
        canActivate: [adminGuard],
      },
      {
        path: 'pacientes',
        loadComponent: () =>
          import('./components/pacientes/pacientes-list/pacientes-list').then(
            (m) => m.PacientesList,
          ),
      },
      {
        path: 'pacientes/nuevo',
        loadComponent: () =>
          import('./components/pacientes/paciente-form/paciente-form').then(
            (m) => m.PacienteForm,
          ),
      },
      {
        path: 'pacientes/:id/editar',
        loadComponent: () =>
          import('./components/pacientes/paciente-form/paciente-form').then(
            (m) => m.PacienteForm,
          ),
      },
      {
        path: 'citas',
        loadComponent: () =>
          import('./components/citas/citas-list/citas-list').then(
            (m) => m.CitasList,
          ),
      },
      {
        path: 'citas/nueva',
        loadComponent: () =>
          import('./components/citas/cita-form/cita-form').then(
            (m) => m.CitaForm,
          ),
      },
      {
        path: 'usuarios',
        loadComponent: () =>
          import('./components/usuarios/usuarios-list/usuarios-list').then(
            (m) => m.UsuariosList,
          ),
        canActivate: [adminGuard],
      },
      {
        path: 'usuarios/nuevo',
        loadComponent: () =>
          import('./components/usuarios/usuarios-form/usuarios-form').then(
            (m) => m.UsuariosForm,
          ),
        canActivate: [adminGuard],
      },
      {
        path: 'usuarios/:id/editar',
        loadComponent: () =>
          import('./components/usuarios/usuarios-form/usuarios-form').then(
            (m) => m.UsuariosForm,
          ),
        canActivate: [adminGuard],
      },
      {
        path: 'pagos',
        loadComponent: () =>
          import('./components/pagos/pagos/pagos').then(
            (m) => m.PagosComponent,
          ),
      },
      {
        path: 'pagos/pasarela',
        loadComponent: () =>
          import('./components/pagos/pasarela-pagos/pasarela-pagos').then(
            (m) => m.PasarelaPagosComponent,
          ),
        canActivate: [rolesGuard(['ADMIN', 'RECEPCIONISTA'])],
      },
      {
        path: 'medico/citas',
        loadComponent: () =>
          import('./components/medico-panel/medico-citas/medico-citas').then(
            (m) => m.MedicoCitasComponent,
          ),
      },
    ],
  },
];
