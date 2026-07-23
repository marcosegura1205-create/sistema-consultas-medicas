import { Component, inject, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { RouterLink } from '@angular/router';
import { PagoService } from '../../../core/services/pago';
import { AuthService } from '../../../core/services/auth';
import { Pago } from '../../../models/pago.model';

// SweetAlert2 global
declare const Swal: any;

@Component({
  selector: 'app-pagos',
  standalone: true,
  imports: [CommonModule, FormsModule, RouterLink],
  templateUrl: './pagos.html',
  styleUrl: './pagos.scss',
})
export class PagosComponent implements OnInit {
  private readonly roleMedico = 'MEDICO' as any;

  pagoEstadoClass(estado: Pago['estadoPago']): string {
    switch (estado) {
      case 'PENDIENTE':
        return 'status-pending';
      case 'PAGADO':
        return 'status-paid';
      case 'RECHAZADO':
        return 'status-rejected';
      default:
        return '';
    }
  }

  citaEstadoClass(estado: Pago['estadoCita']): string {
    return '';
  }

  private pagoService = inject(PagoService);
  public authService = inject(AuthService);

  get isMedico(): boolean {
    const user = this.authService.getUser() as any;
    return user?.rol === 'MEDICO';
  }

  pagos: Pago[] = [];
  loading = false;
  error = '';

  medicoId: number | null = null;

  ngOnInit(): void {
    this.loadPagos();
  }

  private loadPagos(): void {
    this.loading = true;
    this.error = '';

    const user = this.authService.getUser() as any;
    if (user?.rol === ('MEDICO' as any)) {
      this.medicoId = null;
    }

    this.pagoService.listar(this.medicoId ?? undefined).subscribe({
      next: (data) => {
        this.pagos = data;
        this.loading = false;
      },
      error: (err) => {
        this.error = 'Error al cargar pagos';
        this.loading = false;
      },
    });
  }

  cambiarEstado(pago: Pago, nuevoEstado: Pago['estadoPago']): void {
    const isOk = (e: Pago['estadoPago']) =>
      e !== pago.estadoPago &&
      (nuevoEstado === 'PAGADO' || nuevoEstado === 'RECHAZADO');

    if (!isOk(nuevoEstado)) return;

    Swal.fire({
      title: '¿Actualizar estado del pago?',
      text: `Nuevo estado: ${nuevoEstado}`,
      icon: 'question',
      showCancelButton: true,
      confirmButtonText: 'Actualizar',
      cancelButtonText: 'Cancelar',
      background: '#1c2333',
      color: '#e6edf3',
      confirmButtonColor: '#3fb950',
      cancelButtonColor: '#6e7681',
    }).then((res: any) => {
      if (!res.isConfirmed) return;

      this.pagoService.cambiarEstado(pago.id, nuevoEstado).subscribe({
        next: () => {
          Swal.fire({
            icon: 'success',
            title: 'Estado actualizado',
            background: '#1c2333',
            color: '#e6edf3',
            confirmButtonColor: '#3fb950',
          });
          this.loadPagos();
        },
        error: (err) => {
          const msg = err?.error?.error || 'Error al actualizar estado';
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
    });
  }
}
