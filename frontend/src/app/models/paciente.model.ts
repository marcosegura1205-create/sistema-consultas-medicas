export interface Paciente {
  id: number;
  dni: string;
  nombre: string;
  apellido: string;
  fechaNacimiento: string;
  telefono: string;
  email: string;
  direccion: string;
  genero: 'MASCULINO' | 'FEMENINO' | 'OTRO';
  activo: boolean;
}

export interface PacienteRequest {
  dni: string;
  nombre: string;
  apellido: string;
  fechaNacimiento: string;
  telefono: string;
  email: string;
  direccion: string;
  genero: 'MASCULINO' | 'FEMENINO' | 'OTRO';
}