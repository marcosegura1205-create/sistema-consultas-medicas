import { Component, inject, OnInit } from '@angular/core';
import { RouterLink } from '@angular/router';
import { DashboardService, DashboardStats } from '../../core/services/dashboard';
import { CitaService } from '../../core/services/cita';
import { AuthService } from '../../core/services/auth';
import { CommonModule } from '@angular/common';
import { Cita } from '../../models/cita.model';

interface CalendarDay {
  date: Date;
  isCurrentMonth: boolean;
  hasEvent: boolean;
  citas: Cita[];
}

@Component({
  selector: 'app-dashboard',
  standalone: true,
  imports: [CommonModule, RouterLink],
  templateUrl: './dashboard.html',
  styleUrl: './dashboard.scss',
})
export class Dashboard implements OnInit {
  private dashboardService = inject(DashboardService);
  private citaService = inject(CitaService);
  private authService = inject(AuthService);

  stats: DashboardStats | null = null;
  loading = true;
  error = '';
  isAdmin = false;
  citas: Cita[] = [];
  selectedCita: Cita | null = null;
  showModal = false;

  currentDate = new Date();
  currentMonth = this.currentDate.getMonth();
  currentYear = this.currentDate.getFullYear();
  calendarDays: CalendarDay[] = [];
  weekDays = ['Dom', 'Lun', 'Mar', 'Mié', 'Jue', 'Vie', 'Sáb'];
  monthNames = [
    'Enero', 'Febrero', 'Marzo', 'Abril', 'Mayo', 'Junio',
    'Julio', 'Agosto', 'Septiembre', 'Octubre', 'Noviembre', 'Diciembre'
  ];

  ngOnInit() {
    this.isAdmin = this.authService.hasRole('ADMIN');
    this.loadStats();
    if (this.isAdmin) {
      this.loadCitas();
    }
  }

  loadStats() {
    this.dashboardService.getStats().subscribe({
      next: (data) => {
        this.stats = data;
        this.loading = false;
      },
      error: () => {
        this.error = 'Error al cargar estadísticas';
        this.loading = false;
      },
    });
  }

  loadCitas() {
    this.citaService.listar().subscribe({
      next: (citas) => {
        this.citas = citas;
        this.generateCalendar();
      },
      error: () => {
        this.error = 'Error al cargar citas';
      },
    });
  }

  generateCalendar() {
    this.calendarDays = [];
    const firstDay = new Date(this.currentYear, this.currentMonth, 1);
    const lastDay = new Date(this.currentYear, this.currentMonth + 1, 0);
    const startDayOfWeek = firstDay.getDay();
    const daysInMonth = lastDay.getDate();

    const prevMonthLastDay = new Date(this.currentYear, this.currentMonth, 0).getDate();
    for (let i = startDayOfWeek - 1; i >= 0; i--) {
      const date = new Date(this.currentYear, this.currentMonth - 1, prevMonthLastDay - i);
      this.calendarDays.push({
        date,
        isCurrentMonth: false,
        hasEvent: this.hasCitas(date),
        citas: this.getCitasForDate(date)
      });
    }

    for (let i = 1; i <= daysInMonth; i++) {
      const date = new Date(this.currentYear, this.currentMonth, i);
      this.calendarDays.push({
        date,
        isCurrentMonth: true,
        hasEvent: this.hasCitas(date),
        citas: this.getCitasForDate(date)
      });
    }

    const remainingDays = 42 - this.calendarDays.length;
    for (let i = 1; i <= remainingDays; i++) {
      const date = new Date(this.currentYear, this.currentMonth + 1, i);
      this.calendarDays.push({
        date,
        isCurrentMonth: false,
        hasEvent: this.hasCitas(date),
        citas: this.getCitasForDate(date)
      });
    }
  }

  hasCitas(date: Date): boolean {
    const dateStr = this.formatDate(date);
    return this.citas.some(cita => cita.fecha === dateStr);
  }

  getCitasForDate(date: Date): Cita[] {
    const dateStr = this.formatDate(date);
    return this.citas.filter(cita => cita.fecha === dateStr);
  }

  formatDate(date: Date): string {
    const year = date.getFullYear();
    const month = String(date.getMonth() + 1).padStart(2, '0');
    const day = String(date.getDate()).padStart(2, '0');
    return `${year}-${month}-${day}`;
  }

  previousMonth() {
    if (this.currentMonth === 0) {
      this.currentMonth = 11;
      this.currentYear--;
    } else {
      this.currentMonth--;
    }
    this.generateCalendar();
  }

  nextMonth() {
    if (this.currentMonth === 11) {
      this.currentMonth = 0;
      this.currentYear++;
    } else {
      this.currentMonth++;
    }
    this.generateCalendar();
  }

  onDateClick(day: CalendarDay) {
    if (day.citas.length > 0) {
      this.selectedCita = day.citas[0];
      this.showModal = true;
    }
  }

  closeModal() {
    this.showModal = false;
    this.selectedCita = null;
  }
}