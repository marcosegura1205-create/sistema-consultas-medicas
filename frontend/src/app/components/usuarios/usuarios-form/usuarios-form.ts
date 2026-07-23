import { Component, inject, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { ActivatedRoute, Router, RouterLink } from '@angular/router';
import { Header } from '../../layout/header/header';

import {
  UsuarioService,
  UsuarioRequest,
} from '../../../core/services/usuario.service';

// SweetAlert2 global
declare const Swal: any;

@Component({
  selector: 'app-usuarios-form',
  standalone: true,
  imports: [CommonModule, FormsModule, RouterLink, Header],
  templateUrl: './usuarios-form.html',
  styleUrl: './usuarios-form.scss',
})
export class UsuariosForm implements OnInit {
  private route = inject(ActivatedRoute);
  private router = inject(Router);
  private usuarioService = inject(UsuarioService);

  // Roles disponibles (centralizado; puedes cambiar fácilmente)
  roles = [
    { value: 'ADMIN', label: 'ADMIN' },
    { value: 'RECEPCIONISTA', label: 'RECEPCIONISTA' },
    { value: 'MEDICO', label: 'MÉDICO' },
  ];

  isEdit = false;
  usuarioId: number | null = null;
  loading = false;
  error = '';

  usuario: UsuarioRequest = {
    username: '',
    password: '',
    nombre: '',
    apellido: '',
    email: '',
    rol: 'ADMIN',
    activo: true,
  };

  ngOnInit(): void {
    const idParam = this.route.snapshot.paramMap.get('id');
    this.usuarioId = idParam ? Number(idParam) : null;

    if (this.usuarioId) {
      this.isEdit = true;
      this.loadUsuario(this.usuarioId);
    }
  }

  private loadUsuario(id: number) {
    this.loading = true;
    this.error = '';

    this.usuarioService.buscar(id).subscribe({
      next: (u: any) => {
        // UsuarioResponse tiene: id, username, nombre, apellido, email, rol, activo
        this.usuario = {
          username: u.username ?? '',
          password: '', // se deja en blanco; si el admin escribe algo se actualizará
          nombre: u.nombre ?? '',
          apellido: u.apellido ?? '',
          email: u.email ?? '',
          rol:
            typeof u.rol === 'string'
              ? u.rol
              : (u.rol?.toString?.() ?? 'ADMIN'),
          activo: u.activo ?? true,
        };
        this.loading = false;
      },
      error: (e) => {
        this.loading = false;
        this.error = e?.error?.message || 'Error al cargar usuario';
      },
    });
  }

  onSubmit() {
    this.loading = true;
    this.error = '';

    if (!this.usuarioId) {
      // CREATE
      this.usuarioService.crear(this.usuario).subscribe({
        next: () => {
          Swal.fire({
            icon: 'success',
            title: 'Usuario creado',
            text: 'El usuario ha sido registrado correctamente',
            background: '#1c2333',
            color: '#e6edf3',
            confirmButtonColor: '#3fb950',
          });
          this.router.navigate(['/usuarios']);
        },
        error: (err) => {
          this.loading = false;
          Swal.fire({
            icon: 'error',
            title: 'Error',
            text: err?.error?.message || 'Error al crear usuario',
            background: '#1c2333',
            color: '#e6edf3',
            confirmButtonColor: '#f85149',
          });
        },
      });
      return;
    }

    // EDIT
    // Backend UsuarioRequest tiene password opcional: si se envía en blanco,
    // el backend conserva la contraseña actual. Si el admin escribió una nueva,
    // se envía tal cual para actualizarla.
    this.usuarioService.actualizar(this.usuarioId, this.usuario).subscribe({
      next: () => {
        this.loading = false;
        Swal.fire({
          icon: 'success',
          title: 'Usuario actualizado',
          text: 'El usuario ha sido actualizado correctamente',
          background: '#1c2333',
          color: '#e6edf3',
          confirmButtonColor: '#3fb950',
        });
        this.router.navigate(['/usuarios']);
      },
      error: (err) => {
        this.loading = false;
        Swal.fire({
          icon: 'error',
          title: 'Error',
          text: err?.error?.message || 'Error al actualizar usuario',
          background: '#1c2333',
          color: '#e6edf3',
          confirmButtonColor: '#f85149',
        });
      },
    });
  }
}
