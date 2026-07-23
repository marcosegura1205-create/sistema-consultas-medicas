import { Injectable, inject } from '@angular/core';
import { HttpClient, HttpHeaders, HttpParams } from '@angular/common/http';
import { Observable } from 'rxjs';
import { API_BASE_URL } from './api-base-url';
import { Cita } from '../../models/cita.model';
import { CitaDoctorView } from '../../models/doctor.model';
import {
  CambioEstadoCitaDoctorRequest,
  FinalizarConsultaRequest,
} from '../../models/doctor.model';

@Injectable({
  providedIn: 'root',
})
export class MedicoPanelService {
  private http = inject(HttpClient);
  private apiUrl = `${API_BASE_URL}/medico`;

  misCitas(fecha?: string): Observable<Cita[]> {
    const params = fecha ? new HttpParams().set('fecha', fecha) : undefined;
    return this.http.get<Cita[]>(`${this.apiUrl}/citas`, { params });
  }

  cambiarEstadoCita(
    citaId: number,
    request: CambioEstadoCitaDoctorRequest,
  ): Observable<Cita> {
    return this.http.put<Cita>(`${this.apiUrl}/cita/${citaId}/estado`, request);
  }

  iniciarConsulta(citaId: number): Observable<Cita> {
    return this.http.put<Cita>(`${this.apiUrl}/cita/${citaId}/iniciar`, {});
  }

  finalizarConsulta(
    citaId: number,
    request: FinalizarConsultaRequest,
  ): Observable<Cita> {
    return this.http.put<Cita>(
      `${this.apiUrl}/cita/${citaId}/finalizar`,
      request,
    );
  }
}
