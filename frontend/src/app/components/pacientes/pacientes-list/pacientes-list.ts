import { Component, inject, OnInit } from '@angular/core';
import { RouterLink } from '@angular/router';
import { PacienteService } from '../../../core/services/paciente';
import { Paciente } from '../../../models/paciente.model';
import { Header } from '../../layout/header/header';
import { CommonModule } from '@angular/common';

// SweetAlert2 global
declare const Swal: any;

@Component({
  selector: 'app-pacientes-list',
  standalone: true,
  imports: [CommonModule, RouterLink, Header],
  templateUrl: './pacientes-list.html',
  styleUrl: './pacientes-list.scss',
})
export class PacientesList implements OnInit {
  private pacienteService = inject(PacienteService);

  pacientes: Paciente[] = [];
  loading = true;
  error = '';

  ngOnInit() {
    this.loadPacientes();
  }

  loadPacientes() {
    this.pacienteService.listar().subscribe({
      next: (data) => {
        this.pacientes = data;
        this.loading = false;
      },
      error: () => {
        this.error = 'Error al cargar pacientes';
        this.loading = false;
      },
    });
  }

  eliminar(id: number) {
    Swal.fire({
      title: '¿Está seguro?',
      text: 'El paciente será eliminado',
      icon: 'warning',
      showCancelButton: true,
      confirmButtonText: 'Sí, eliminar',
      cancelButtonText: 'Cancelar',
      background: '#1c2333',
      color: '#e6edf3',
      confirmButtonColor: '#f85149',
      cancelButtonColor: '#6e7681'
    }).then((result: any) => {
      if (result.isConfirmed) {
        this.pacienteService.eliminar(id).subscribe({
          next: () => {
            Swal.fire({
              icon: 'success',
              title: 'Eliminado',
              text: 'El paciente ha sido eliminado',
              background: '#1c2333',
              color: '#e6edf3',
              confirmButtonColor: '#3fb950'
            });
            this.pacientes = this.pacientes.filter((p) => p.id !== id);
          },
          error: (err) => {
            const mensaje = err.error?.error || 'Error al eliminar paciente';
            Swal.fire({
              icon: 'error',
              title: 'Error',
              text: mensaje,
              background: '#1c2333',
              color: '#e6edf3',
              confirmButtonColor: '#f85149'
            });
          },
        });
      }
    });
  }
}