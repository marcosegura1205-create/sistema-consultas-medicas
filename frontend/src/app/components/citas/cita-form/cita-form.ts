import { Component, inject, OnInit } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { Router, RouterLink } from '@angular/router';
import { CitaService } from '../../../core/services/cita';
import { MedicoService } from '../../../core/services/medico';
import { PacienteService } from '../../../core/services/paciente';
import { Medico } from '../../../models/medico.model';
import { Paciente } from '../../../models/paciente.model';
import { CitaRequest } from '../../../models/cita.model';
import { CommonModule } from '@angular/common';

// SweetAlert2 global
declare const Swal: any;

@Component({
  selector: 'app-cita-form',
  standalone: true,
  imports: [CommonModule, FormsModule, RouterLink],
  templateUrl: './cita-form.html',
  styleUrl: './cita-form.scss',
})
export class CitaForm implements OnInit {
  private citaService = inject(CitaService);
  private medicoService = inject(MedicoService);
  private pacienteService = inject(PacienteService);
  private router = inject(Router);

  medicos: Medico[] = [];
  pacientes: Paciente[] = [];
  loading = false;
  error = '';

  cita: CitaRequest = {
    pacienteId: 0,
    medicoId: 0,
    fecha: '',
    hora: '',
  };

  ngOnInit() {
    this.loadMedicos();
    this.loadPacientes();
  }

  loadMedicos() {
    this.medicoService.listarActivos().subscribe({
      next: (data) => {
        this.medicos = data;
      },
      error: () => {
        this.error = 'Error al cargar médicos';
      },
    });
  }

  loadPacientes() {
    this.pacienteService.listar().subscribe({
      next: (data) => {
        this.pacientes = data;
      },
      error: () => {
        this.error = 'Error al cargar pacientes';
      },
    });
  }

  onSubmit() {
    if (!this.cita.pacienteId || !this.cita.medicoId || !this.cita.fecha || !this.cita.hora) {
      this.error = 'Por favor complete todos los campos';
      return;
    }

    this.loading = true;
    this.error = '';

    this.citaService.crear(this.cita).subscribe({
      next: () => {
        Swal.fire({
          icon: 'success',
          title: 'Cita Agendada',
          text: 'La cita ha sido agendada correctamente',
          background: '#1c2333',
          color: '#e6edf3',
          confirmButtonColor: '#3fb950'
        });
        this.router.navigate(['/citas']);
      },
      error: (err) => {
        const mensaje = err.error?.error || 'Error al crear cita';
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