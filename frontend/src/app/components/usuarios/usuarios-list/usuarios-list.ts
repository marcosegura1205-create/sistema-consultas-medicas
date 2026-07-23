import { Component, OnInit, inject } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { Header } from '../../layout/header/header';
import { Router, RouterLink } from '@angular/router';
import { UsuarioService } from '../../../core/services/usuario.service';

import { Usuario } from '../../../models/usuario.model';

@Component({
  selector: 'app-usuarios-list',
  standalone: true,
  imports: [CommonModule, FormsModule, Header, RouterLink],
  templateUrl: './usuarios-list.html',
  styleUrl: './usuarios-list.scss',
})
export class UsuariosList implements OnInit {
  private usuarioService = inject(UsuarioService);
  private router = inject(Router);

  usuarios: Usuario[] = [];
  loading = false;
  error: string | null = null;

  ngOnInit(): void {
    this.cargar();
  }

  cargar() {
    this.loading = true;
    this.error = null;
    this.usuarioService.listar().subscribe({
      next: (data) => (this.usuarios = data),
      error: (e) =>
        (this.error = e?.error?.message || 'Error cargando usuarios'),
      complete: () => (this.loading = false),
    });
  }

  // ACTIVAR / DESACTIVAR
  toggleActivo(usuario: Usuario) {
    const accion = usuario.activo
      ? this.usuarioService.desactivar(usuario.id)
      : this.usuarioService.activar(usuario.id);

    accion.subscribe({
      next: () => this.cargar(),
      error: (e) =>
        (this.error =
          e?.error?.message ||
          `Error al ${usuario.activo ? 'desactivar' : 'activar'} usuario`),
    });
  }

  // ELIMINAR
  eliminar(id: number) {
    if (!confirm('¿Seguro que deseas eliminar este usuario?')) return;
    this.usuarioService.eliminar(id).subscribe({
      next: () => this.cargar(),
      error: (e) =>
        (this.error = e?.error?.message || 'Error eliminando usuario'),
    });
  }

  // CREAR / EDITAR (redirigimos a usuarios-form)
  abrirCrear() {
    this.router.navigate(['/usuarios/nuevo']);
  }

  abrirEditar(id: number) {
    this.router.navigate(['/usuarios', id, 'editar']);
  }
}
