import { Component, inject, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { MedicoPanelService } from '../../../core/services/medico-panel.service';
import { CitaDoctorView } from '../../../models/doctor.model';

// SweetAlert2 global
declare const Swal: any;

@Component({
  selector: 'app-medico-citas',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './medico-citas.html',
  styleUrl: './medico-citas.scss',
})
export class MedicoCitasComponent implements OnInit {
  private medicoPanelService = inject(MedicoPanelService);

  citas: CitaDoctorView[] = [];
  loading = false;
  error = '';

  fechaInput = '';

  // para rechazar
  motivoRechazo: Record<number, string> = {};

  ngOnInit(): void {
    this.load();
  }

  private load(): void {
    this.loading = true;
    this.error = '';

    this.medicoPanelService.misCitas(this.fechaInput || undefined).subscribe({
      next: (data) => {
        this.citas = data;
        this.loading = false;
      },
      error: () => {
        this.error = 'Error al cargar mis citas';
        this.loading = false;
      },
    });
  }

  cambiarEstado(cita: CitaDoctorView, nuevoEstado: string): void {
    const req: any = { estado: nuevoEstado };

    if (nuevoEstado === 'RECHAZADA') {
      const motivo = (this.motivoRechazo[cita.id] || '').trim();
      if (!motivo) {
        Swal.fire({
          icon: 'error',
          title: 'Falta motivo',
          text: 'El motivo de rechazo es obligatorio',
          background: '#1c2333',
          color: '#e6edf3',
          confirmButtonColor: '#f85149',
        });
        return;
      }
      req.motivoRechazo = motivo;
    }

    this.medicoPanelService.cambiarEstadoCita(cita.id, req).subscribe({
      next: () => {
        Swal.fire({
          icon: 'success',
          title: 'Estado actualizado',
          background: '#1c2333',
          color: '#e6edf3',
          confirmButtonColor: '#3fb950',
        });
        this.load();
      },
      error: (err) => {
        const msg = err?.error?.error || 'Error al cambiar estado';
        Swal.fire({
          icon: 'error',
          title: 'Error',
          text: msg,
          background: '#1c2333',
          color: '#e6edf3',
          confirmButtonColor: '#f85149',
        });
      },
    });
  }

  iniciarConsulta(cita: CitaDoctorView): void {
    this.medicoPanelService.iniciarConsulta(cita.id).subscribe({
      next: () => {
        Swal.fire({
          icon: 'success',
          title: 'Consulta iniciada',
          background: '#1c2333',
          color: '#e6edf3',
          confirmButtonColor: '#3fb950',
        });
        this.load();
      },
      error: (err) => {
        const msg = err?.error?.error || 'Error al iniciar consulta';
        Swal.fire({
          icon: 'error',
          title: 'Error',
          text: msg,
          background: '#1c2333',
          color: '#e6edf3',
          confirmButtonColor: '#f85149',
        });
      },
    });
  }

  finalizarConsulta(cita: CitaDoctorView, motivoFinal?: string): void {
    // Para simplificar, reutilizamos un prompt en UI.
    // Un flujo más completo usa un formulario para historia clínica.
    const diagnostico = motivoFinal || '';

    if (!diagnostico.trim()) {
      Swal.fire({
        icon: 'error',
        title: 'Diagnóstico obligatorio',
        text: 'Ingresa un diagnóstico para finalizar la consulta',
        background: '#1c2333',
        color: '#e6edf3',
        confirmButtonColor: '#f85149',
      });
      return;
    }

    const req: any = { diagnostico };

    this.medicoPanelService.finalizarConsulta(cita.id, req).subscribe({
      next: () => {
        Swal.fire({
          icon: 'success',
          title: 'Consulta finalizada',
          background: '#1c2333',
          color: '#e6edf3',
          confirmButtonColor: '#3fb950',
        });
        this.load();
      },
      error: (err) => {
        const msg = err?.error?.error || 'Error al finalizar consulta';
        Swal.fire({
          icon: 'error',
          title: 'Error',
          text: msg,
          background: '#1c2333',
          color: '#e6edf3',
          confirmButtonColor: '#f85149',
        });
      },
    });
  }

  onSubmitFecha(): void {
    this.load();
  }
}
