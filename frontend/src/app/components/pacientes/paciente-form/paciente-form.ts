import { Component, inject, OnInit } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { ActivatedRoute, Router, RouterLink } from '@angular/router';
import { PacienteService } from '../../../core/services/paciente';
import { PacienteRequest } from '../../../models/paciente.model';
import { Header } from '../../layout/header/header';
import { CommonModule } from '@angular/common';

// SweetAlert2 global
declare const Swal: any;

@Component({
  selector: 'app-paciente-form',
  standalone: true,
  imports: [CommonModule, FormsModule, RouterLink, Header],
  templateUrl: './paciente-form.html',
  styleUrl: './paciente-form.scss',
})
export class PacienteForm implements OnInit {
  private pacienteService = inject(PacienteService);
  private route = inject(ActivatedRoute);
  private router = inject(Router);

  isEdit = false;
  pacienteId: number | null = null;
  loading = false;
  error = '';

  paciente: PacienteRequest = {
    dni: '',
    nombre: '',
    apellido: '',
    telefono: '',
    email: '',
    direccion: '',
    fechaNacimiento: '',
    genero: 'MASCULINO',
  };

  ngOnInit() {
    this.pacienteId = this.route.snapshot.paramMap.get('id')
      ? Number(this.route.snapshot.paramMap.get('id'))
      : null;

    if (this.pacienteId) {
      this.isEdit = true;
      this.loadPaciente();
    }
  }

  loadPaciente() {
    if (!this.pacienteId) return;

    this.loading = true;
    this.pacienteService.buscar(this.pacienteId).subscribe({
      next: (data) => {
        this.paciente = {
          dni: data.dni,
          nombre: data.nombre,
          apellido: data.apellido,
          telefono: data.telefono,
          email: data.email,
          direccion: data.direccion,
          fechaNacimiento: data.fechaNacimiento,
          genero: data.genero,
        };
        this.loading = false;
      },
      error: () => {
        this.error = 'Error al cargar paciente';
        this.loading = false;
      },
    });
  }

  onSubmit() {
    this.loading = true;
    this.error = '';

    if (this.isEdit && this.pacienteId) {
      this.pacienteService.actualizar(this.pacienteId, this.paciente).subscribe({
        next: () => {
          Swal.fire({
            icon: 'success',
            title: 'Paciente Actualizado',
            text: 'El paciente ha sido actualizado correctamente',
            background: '#1c2333',
            color: '#e6edf3',
            confirmButtonColor: '#3fb950'
          });
          this.router.navigate(['/pacientes']);
        },
        error: (err) => {
          const mensaje = err.error?.error || 'Error al actualizar paciente';
          Swal.fire({
            icon: 'error',
            title: 'Error',
            text: mensaje,
            background: '#1c2333',
            color: '#e6edf3',
            confirmButtonColor: '#f85149'
          });
          this.loading = false;
        },
      });
    } else {
      this.pacienteService.crear(this.paciente).subscribe({
        next: () => {
          Swal.fire({
            icon: 'success',
            title: 'Paciente Registrado',
            text: 'El paciente ha sido registrado correctamente',
            background: '#1c2333',
            color: '#e6edf3',
            confirmButtonColor: '#3fb950'
          });
          this.router.navigate(['/pacientes']);
        },
        error: (err) => {
          const mensaje = err.error?.error || 'Error al crear paciente';
          Swal.fire({
            icon: 'error',
            title: 'Error',
            text: mensaje,
            background: '#1c2333',
            color: '#e6edf3',
            confirmButtonColor: '#f85149'
          });
          this.loading = false;
        },
      });
    }
  }
}