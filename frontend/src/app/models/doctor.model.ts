export interface CitaDoctorView {
  id: number;
  fecha: string;
  hora: string;
  estado: string;
  motivo?: string;
  motivoRechazo?: string;
  paciente?: {
    id: number;
    nombre: string;
    apellido: string;
  };
  medico?: {
    id: number;
    nombre: string;
    apellido: string;
    especialidad: string;
  };
}

export type CambioEstadoCitaDoctorRequest = {
  estado:
    | 'PROGRAMADA'
    | 'CONFIRMADA'
    | 'CANCELADA'
    | 'COMPLETADA'
    | 'REPROGRAMADA'
    | 'RECHAZADA'
    | string;
  motivoRechazo?: string;
};

export type FinalizarConsultaRequest = {
  diagnostico: string;
  tratamiento?: string;
  observaciones?: string;
  medicamentos?: string;
  indicaciones?: string;
  presionArterial?: string;
  peso?: string;
  talla?: string;
  proximoControl?: string;
};
