import { Injectable, inject } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { API_BASE_URL } from './api-base-url';
import { Pago, PagoRequest } from '../../models/pago.model';

@Injectable({
  providedIn: 'root',
})
export class PagoService {
  private http = inject(HttpClient);

  listar(medicoId?: number): Observable<Pago[]> {
    const url = `${API_BASE_URL}/pagos`;
    const params = medicoId ? { medicoId: String(medicoId) } : undefined;
    return this.http.get<Pago[]>(url, { params });
  }

  registrar(req: PagoRequest): Observable<Pago> {
    if (req.comprobante) {
      // Si envía comprobante, usar multipart (legacy)
      const form = new FormData();
      form.append('citaId', String(req.citaId));
      form.append('monto', String(req.monto));
      form.append('medioPago', req.medioPago);
      if (req.referencia) form.append('referencia', req.referencia);
      form.append('comprobante', req.comprobante);
      return this.http.post<Pago>(`${API_BASE_URL}/pagos`, form);
    }

    // Sin comprobante: enviar como JSON
    return this.http.post<Pago>(`${API_BASE_URL}/pagos`, req);
  }

  cambiarEstado(
    pagoId: number,
    estadoPago: Pago['estadoPago'],
  ): Observable<Pago> {
    return this.http.put<Pago>(`${API_BASE_URL}/pagos/${pagoId}/estado`, {
      estadoPago,
    });
  }
}
