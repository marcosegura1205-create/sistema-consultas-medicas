import { Injectable, inject } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { Cita, CitaRequest } from '../../models/cita.model';

@Injectable({
  providedIn: 'root',
})
export class CitaService {
  private http = inject(HttpClient);
  private apiUrl = 'http://localhost:8080/api/citas';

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

  cancelar(id: number): Observable<Cita> {
    return this.http.put<Cita>(`${this.apiUrl}/${id}/cancelar`, {});
  }

  reprogramar(id: number, fecha: string, hora: string): Observable<Cita> {
    return this.http.put<Cita>(`${this.apiUrl}/${id}/reprogramar`, {
      fecha,
      hora,
    });
  }

  confirmar(id: number): Observable<Cita> {
    return this.http.put<Cita>(`${this.apiUrl}/${id}/confirmar`, {});
  }

  listarPorPaciente(pacienteId: number): Observable<Cita[]> {
    return this.http.get<Cita[]>(`${this.apiUrl}/paciente/${pacienteId}`);
  }
}
