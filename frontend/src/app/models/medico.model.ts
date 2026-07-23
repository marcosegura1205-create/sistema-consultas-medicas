export interface Medico {
  id: number;
  nombre: string;
  apellido: string;
  colegiatura: string;
  especialidad: string;
  telefono: string;
  email: string;
  activo: boolean;
  horarios?: HorarioMedico[];
}

export interface HorarioMedico {
  id: number;
  diaSemana: number;
  horaInicio: string;
  horaFin: string;
  activo: boolean;
}

export interface MedicoRequest {
  nombre: string;
  apellido: string;
  colegiatura: string;
  especialidad: string;
  telefono: string;
  email: string;
}