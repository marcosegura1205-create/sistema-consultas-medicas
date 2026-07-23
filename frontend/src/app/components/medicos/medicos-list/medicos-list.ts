import { Component, inject, OnInit } from '@angular/core';
import { RouterLink } from '@angular/router';
import { MedicoService } from '../../../core/services/medico';
import { Medico } from '../../../models/medico.model';
import { Header } from '../../layout/header/header';
import { CommonModule } from '@angular/common';

// SweetAlert2 global
declare const Swal: any;

@Component({
  selector: 'app-medicos-list',
  standalone: true,
  imports: [CommonModule, RouterLink, Header],
  templateUrl: './medicos-list.html',
  styleUrl: './medicos-list.scss',
})
export class MedicosList implements OnInit {
  private medicoService = inject(MedicoService);

  medicos: Medico[] = [];
  loading = true;
  error = '';

  ngOnInit() {
    this.loadMedicos();
  }

  loadMedicos() {
    this.medicoService.listar().subscribe({
      next: (data) => {
        this.medicos = data;
        this.loading = false;
      },
      error: () => {
        this.error = 'Error al cargar médicos';
        this.loading = false;
      },
    });
  }

  eliminar(id: number) {
    Swal.fire({
      title: '¿Está seguro?',
      text: 'El médico será eliminado',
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
        this.medicoService.eliminar(id).subscribe({
          next: () => {
            Swal.fire({
              icon: 'success',
              title: 'Eliminado',
              text: 'El médico ha sido eliminado',
              background: '#1c2333',
              color: '#e6edf3',
              confirmButtonColor: '#3fb950'
            });
            this.medicos = this.medicos.filter((m) => m.id !== id);
          },
          error: (err) => {
            const mensaje = err.error?.error || 'Error al eliminar médico';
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