export type PagoEstado = 'PENDIENTE' | 'PAGADO' | 'RECHAZADO';

export interface Pago {
  id: number;
  citaId: number;
  monto: number;
  medioPago: 'YAPE' | 'PLIN' | 'TARJETA';
  referencia?: string;
  estadoPago: PagoEstado;
  creadoEn?: string;
  actualizadoEn?: string;

  estadoCita:
    | 'PROGRAMADA'
    | 'CONFIRMADA'
    | 'CANCELADA'
    | 'COMPLETADA'
    | 'REPROGRAMADA';

  // para UI
  pacienteNombre?: string;
  medicoNombre?: string;

  comprobanteBase64?: string;
}

export interface PagoListResponse {
  id: number;
  citaId: number;
  monto: number;
  medioPago: Pago['medioPago'];
  referencia?: string;
  estadoPago: PagoEstado;
  creadoEn?: string;
  actualizadoEn?: string;
  estadoCita: Pago['estadoCita'];
  comprobanteBase64?: string;
}

export interface PagoRequest {
  citaId: number;
  monto: number;
  medioPago: Pago['medioPago'];
  referencia?: string;
  comprobante?: File;
}
