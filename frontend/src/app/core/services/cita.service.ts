import { Injectable, inject } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { API_BASE_URL } from './api-base-url';
import { Cita, CitaRequest } from '../../models/cita.model';

@Injectable({ providedIn: 'root' })
export class CitaService {
  private http = inject(HttpClient);
  private apiUrl = `${API_BASE_URL}/citas`;

  listar(): Observable<Cita[]> {
    return this.http.get<Cita[]>(this.apiUrl);
  }

  buscar(id: number): Observable<Cita> {
    return this.http.get<Cita>(`${this.apiUrl}/${id}`);
  }

  crear(cita: CitaRequest): Observable<Cita> {
    return this.http.post<Cita>(this.apiUrl, cita);
  }

  actualizar(id: number, cita: CitaRequest): Observable<Cita> {
    return this.http.put<Cita>(`${this.apiUrl}/${id}`, cita);
  }

  eliminar(id: number): Observable<void> {
    return this.http.delete<void>(`${this.apiUrl}/${id}`);
  }

  reprogramar(id: number, fecha: string, hora: string): Observable<Cita> {
    return this.http.put<Cita>(`${this.apiUrl}/${id}/reprogramar`, {
      fecha,
      hora,
    });
  }

  listarPorPaciente(pacienteId: number): Observable<Cita[]> {
    return this.http.get<Cita[]>(`${this.apiUrl}/paciente/${pacienteId}`);
  }

  cambiarEstado(id: number, estado: Cita['estado']): Observable<Cita> {
    return this.http.put<Cita>(`${this.apiUrl}/${id}/estado`, { estado });
  }

  confirmar(id: number): Observable<Cita> {
    return this.http.put<Cita>(`${this.apiUrl}/${id}/confirmar`, {});
  }

  cancelar(id: number): Observable<Cita> {
    return this.http.put<Cita>(`${this.apiUrl}/${id}/cancelar`, {});
  }
}
