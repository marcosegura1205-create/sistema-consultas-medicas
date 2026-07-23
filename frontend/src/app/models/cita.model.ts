export interface Cita {
  id: number;
  fecha: string;
  hora: string;
  motivo: string;
  motivoRechazo?: string;
  observaciones?: string;
  estado:
    | 'PROGRAMADA'
    | 'CONFIRMADA'
    | 'RECHAZADA'
    | 'EN_CONSULTA'
    | 'FINALIZADA'
    | 'CANCELADA'
    | 'REPROGRAMADA';

  paciente: {
    id: number;
    nombre: string;
    apellido: string;
    dni?: string;
  };
  medico: {
    id: number;
    nombre: string;
    apellido: string;
    especialidad: string;
  };
}

export interface CitaRequest {
  pacienteId: number;
  medicoId: number;
  fecha: string;
  hora: string;
}

export interface DashboardStats {
  totalCitas: number;
  citasHoy: number;
  totalPacientes: number;
  totalMedicos: number;
  citasPorEstado: { [key: string]: number };
}
