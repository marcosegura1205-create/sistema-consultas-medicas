import { Component, EventEmitter, Output } from '@angular/core';

export type EstadoCitaTab =
  | 'TODOS'
  | 'PROGRAMADA'
  | 'CONFIRMADA'
  | 'RECHAZADA'
  | 'EN_CONSULTA'
  | 'FINALIZADA'
  | 'CANCELADA'
  | 'REPROGRAMADA';

@Component({
  selector: 'app-citas-list-filter',
  standalone: true,
  templateUrl: './citas-list-filter.component.html',
  styleUrls: ['./citas-list-filter.component.scss'],
})
export class CitasListFilterComponent {
  estadoSeleccionado: EstadoCitaTab = 'TODOS';

  @Output() estadoChange = new EventEmitter<EstadoCitaTab>();
  @Output() searchChange = new EventEmitter<string>();

  onTabChange(estado: EstadoCitaTab) {
    this.estadoSeleccionado = estado;
    this.estadoChange.emit(this.estadoSeleccionado);
  }

  onSearch(input: string) {
    this.searchChange.emit(input.trim());
  }
}
