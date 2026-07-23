import { Component, inject, OnInit } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { ActivatedRoute, Router, RouterLink } from '@angular/router';
import { MedicoService } from '../../../core/services/medico';
import { MedicoRequest } from '../../../models/medico.model';
import { Header } from '../../layout/header/header';
import { CommonModule } from '@angular/common';

// SweetAlert2 global
declare const Swal: any;

@Component({
  selector: 'app-medico-form',
  standalone: true,
  imports: [CommonModule, FormsModule, RouterLink, Header],
  templateUrl: './medico-form.html',
  styleUrl: './medico-form.scss',
})
export class MedicoForm implements OnInit {
  private medicoService = inject(MedicoService);
  private route = inject(ActivatedRoute);
  private router = inject(Router);

  isEdit = false;
  medicoId: number | null = null;
  loading = false;
  error = '';

  medico: MedicoRequest = {
    nombre: '',
    apellido: '',
    colegiatura: '',
    especialidad: '',
    telefono: '',
    email: '',
  };

  ngOnInit() {
    this.medicoId = this.route.snapshot.paramMap.get('id')
      ? Number(this.route.snapshot.paramMap.get('id'))
      : null;

    if (this.medicoId) {
      this.isEdit = true;
      this.loadMedico();
    }
  }

  loadMedico() {
    if (!this.medicoId) return;

    this.loading = true;
    this.medicoService.buscar(this.medicoId).subscribe({
      next: (data) => {
        this.medico = {
          nombre: data.nombre,
          apellido: data.apellido,
          colegiatura: data.colegiatura,
          especialidad: data.especialidad,
          telefono: data.telefono,
          email: data.email,
        };
        this.loading = false;
      },
      error: () => {
        this.error = 'Error al cargar médico';
        this.loading = false;
      },
    });
  }

  onSubmit() {
    this.loading = true;
    this.error = '';

    if (this.isEdit && this.medicoId) {
      this.medicoService.actualizar(this.medicoId, this.medico).subscribe({
        next: () => {
          Swal.fire({
            icon: 'success',
            title: 'Médico Actualizado',
            text: 'El médico ha sido actualizado correctamente',
            background: '#1c2333',
            color: '#e6edf3',
            confirmButtonColor: '#3fb950',
          });
          this.router.navigate(['/medicos']);
        },
        error: (err) => {
          const mensaje = err.error?.error || 'Error al actualizar médico';
          Swal.fire({
            icon: 'error',
            title: 'Error',
            text: mensaje,
            background: '#1c2333',
            color: '#e6edf3',
            confirmButtonColor: '#f85149',
          });
          this.loading = false;
        },
      });
    } else {
      this.medicoService.crear(this.medico).subscribe({
        next: () => {
          Swal.fire({
            icon: 'success',
            title: 'Médico Creado',
            text: 'El médico ha sido registrado correctamente',
            background: '#1c2333',
            color: '#e6edf3',
            confirmButtonColor: '#3fb950',
          });
          this.router.navigate(['/medicos']);
        },
        error: (err) => {
          const mensaje = err.error?.error || 'Error al crear médico';
          Swal.fire({
            icon: 'error',
            title: 'Error',
            text: mensaje,
            background: '#1c2333',
            color: '#e6edf3',
            confirmButtonColor: '#f85149',
          });
          this.loading = false;
        },
      });
    }
  }
}
