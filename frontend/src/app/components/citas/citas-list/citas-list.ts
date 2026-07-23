import { Component, inject, OnInit } from '@angular/core';
import { RouterLink } from '@angular/router';
import { CitaService } from '../../../core/services/cita.service';
import { Cita } from '../../../models/cita.model';
import { Header } from '../../layout/header/header';
import { CommonModule } from '@angular/common';
import {
  CitasListFilterComponent,
  EstadoCitaTab,
} from './citas-list-filter/citas-list-filter.component';

declare const Swal: any;

@Component({
  selector: 'app-citas-list',
  standalone: true,
  imports: [CommonModule, RouterLink, Header, CitasListFilterComponent],
  templateUrl: './citas-list.html',
  styleUrl: './citas-list.scss',
})
export class CitasList implements OnInit {
  private citaService = inject(CitaService);

  citas: Cita[] = [];
  citasFiltradas: Cita[] = [];

  loading = true;
  error = '';

  estadoFiltro: EstadoCitaTab = 'TODOS';
  busqueda = '';

  ngOnInit() {
    this.loadCitas();
  }

  loadCitas() {
    this.loading = true;
    this.citaService.listar().subscribe({
      next: (data) => {
        this.citas = data;
        this.aplicarFiltros();
        this.loading = false;
      },
      error: () => {
        this.error = 'Error al cargar citas';
        this.loading = false;
      },
    });
  }

  onEstadoChange(estado: EstadoCitaTab) {
    this.estadoFiltro = estado;
    this.aplicarFiltros();
  }

  onSearchChange(termino: string) {
    this.busqueda = termino.toLowerCase();
    this.aplicarFiltros();
  }

  private aplicarFiltros() {
    let resultado = this.citas;

    if (this.estadoFiltro !== 'TODOS') {
      resultado = resultado.filter((c) => c.estado === this.estadoFiltro);
    }

    if (this.busqueda) {
      resultado = resultado.filter((c) => {
        const nombreCompleto =
          `${c.paciente?.nombre ?? ''} ${c.paciente?.apellido ?? ''}`.toLowerCase();
        const dni = (c.paciente?.dni ?? '').toLowerCase();
        return (
          nombreCompleto.includes(this.busqueda) || dni.includes(this.busqueda)
        );
      });
    }

    this.citasFiltradas = resultado;
  }

  cambiarEstado(citaId: number, nuevoEstado: Cita['estado']): void {
    this.citaService.cambiarEstado(citaId, nuevoEstado).subscribe({
      next: () => {
        Swal.fire({
          icon: 'success',
          title: 'Estado actualizado',
          background: '#1c2333',
          color: '#e6edf3',
          confirmButtonColor: '#3fb950',
        });
        this.loadCitas();
      },
      error: (err: any) => {
        const msg =
          err?.error?.error || `Error al cambiar estado (${nuevoEstado})`;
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

  rechazar(citaId: number): void {
    Swal.fire({
      title: 'Motivo de rechazo',
      input: 'text',
      inputPlaceholder: 'Ej: Médico no disponible en ese horario',
      showCancelButton: true,
      confirmButtonText: 'Rechazar',
      cancelButtonText: 'Cancelar',
      background: '#1c2333',
      color: '#e6edf3',
      confirmButtonColor: '#f85149',
      cancelButtonColor: '#6e7681',
    }).then((result: any) => {
      if (result.isConfirmed) {
        this.cambiarEstado(citaId, 'RECHAZADA');
      }
    });
  }

  cancelar(id: number) {
    Swal.fire({
      title: '¿Está seguro?',
      text: 'La cita será cancelada',
      icon: 'warning',
      showCancelButton: true,
      confirmButtonText: 'Sí, cancelar',
      cancelButtonText: 'No',
      background: '#1c2333',
      color: '#e6edf3',
      confirmButtonColor: '#f85149',
      cancelButtonColor: '#6e7681',
    }).then((result: any) => {
      if (result.isConfirmed) {
        this.citaService.cancelar(id).subscribe({
          next: () => {
            Swal.fire({
              icon: 'success',
              title: 'Cita Cancelada',
              text: 'La cita ha sido cancelada',
              background: '#1c2333',
              color: '#e6edf3',
              confirmButtonColor: '#3fb950',
            });
            this.loadCitas();
          },
          error: (err) => {
            const mensaje = err.error?.error || 'Error al cancelar cita';
            Swal.fire({
              icon: 'error',
              title: 'Error',
              text: mensaje,
              background: '#1c2333',
              color: '#e6edf3',
              confirmButtonColor: '#f85149',
            });
          },
        });
      }
    });
  }

  eliminar(id: number) {
    Swal.fire({
      title: '¿Está seguro?',
      text: 'La cita será eliminada permanentemente',
      icon: 'warning',
      showCancelButton: true,
      confirmButtonText: 'Sí, eliminar',
      cancelButtonText: 'No',
      background: '#1c2333',
      color: '#e6edf3',
      confirmButtonColor: '#f85149',
      cancelButtonColor: '#6e7681',
    }).then((result: any) => {
      if (result.isConfirmed) {
        this.citaService.eliminar(id).subscribe({
          next: () => {
            Swal.fire({
              icon: 'success',
              title: 'Eliminado',
              text: 'La cita ha sido eliminada',
              background: '#1c2333',
              color: '#e6edf3',
              confirmButtonColor: '#3fb950',
            });
            this.citas = this.citas.filter((c) => c.id !== id);
            this.aplicarFiltros();
          },
          error: (err) => {
            const mensaje = err.error?.error || 'Error al eliminar cita';
            Swal.fire({
              icon: 'error',
              title: 'Error',
              text: mensaje,
              background: '#1c2333',
              color: '#e6edf3',
              confirmButtonColor: '#f85149',
            });
          },
        });
      }
    });
  }

  getEstadoClass(estado: string): string {
    switch (estado) {
      case 'PROGRAMADA':
        return 'status-pending';
      case 'CONFIRMADA':
        return 'status-confirmed';
      case 'EN_CONSULTA':
        return 'status-in-progress';
      case 'FINALIZADA':
        return 'status-completed';
      case 'RECHAZADA':
        return 'status-rejected';
      case 'CANCELADA':
        return 'status-cancelled';
      case 'REPROGRAMADA':
        return 'status-rescheduled';
      default:
        return '';
    }
  }

  getEstadoLabel(estado: string): string {
    switch (estado) {
      case 'PROGRAMADA':
        return 'Programada';
      case 'CONFIRMADA':
        return 'Confirmada';
      case 'EN_CONSULTA':
        return 'En consulta';
      case 'FINALIZADA':
        return 'Finalizada';
      case 'RECHAZADA':
        return 'Rechazada';
      case 'CANCELADA':
        return 'Cancelada';
      case 'REPROGRAMADA':
        return 'Reprogramada';
      default:
        return estado;
    }
  }
}
