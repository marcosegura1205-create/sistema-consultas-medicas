import { Component, inject } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { PagoService } from '../../../core/services/pago';
import { CitaService } from '../../../core/services/cita';
import { Cita } from '../../../models/cita.model';
import { RouterLink } from '@angular/router';

declare const Swal: any;

@Component({
  selector: 'app-pasarela-pagos',
  standalone: true,
  imports: [CommonModule, FormsModule, RouterLink],
  templateUrl: './pasarela-pagos.html',
  styleUrl: './pasarela-pagos.scss',
})
export class PasarelaPagosComponent {
  private pagoService = inject(PagoService);
  private citaService = inject(CitaService);

  citas: Cita[] = [];
  loadingCitas = false;

  medioPago: 'YAPE' | 'PLIN' | 'TARJETA' = 'YAPE';
  citaId = 0;
  monto: number | null = null;
  referencia = '';
  loading = false;

  ngOnInit(): void {
    this.loadCitas();
  }

  private loadCitas(): void {
    this.loadingCitas = true;
    this.citaService.listar().subscribe({
      next: (data) => {
        this.citas = data;
        this.loadingCitas = false;
      },
      error: () => {
        this.loadingCitas = false;
      },
    });
  }

  registrar(): void {
    if (!this.citaId || !this.monto) {
      Swal.fire({
        icon: 'error',
        title: 'Campos incompletos',
        text: 'Seleccione cita y monto',
        background: '#1c2333',
        color: '#e6edf3',
        confirmButtonColor: '#f85149',
      });
      return;
    }

    this.loading = true;

    this.pagoService
      .registrar({
        citaId: this.citaId,
        monto: this.monto,
        medioPago: this.medioPago,
        referencia: this.referencia || undefined,
      })
      .subscribe({
        next: () => {
          this.loading = false;
          Swal.fire({
            icon: 'success',
            title: 'Pago registrado',
            text: 'El pago quedó pendiente para revisión',
            background: '#1c2333',
            color: '#e6edf3',
            confirmButtonColor: '#3fb950',
          });
          this.reset();
        },
        error: (err) => {
          this.loading = false;
          const msg = err?.error?.error || 'Error al registrar pago';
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

  private reset(): void {
    this.citaId = 0;
    this.monto = null;
    this.referencia = '';
  }
}
