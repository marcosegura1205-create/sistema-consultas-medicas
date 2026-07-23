package pe.edu.utp.consultas_medicas.service;

import pe.edu.utp.consultas_medicas.dto.response.DashboardStatsResponse;

/**
 * Interfaz del servicio de dashboard.
 *
 * @author Sistema de Consultas Médicas
 * @version 1.0
 * @since 2026
 */
public interface DashboardService {

    /**
     * Obtiene las estadísticas del dashboard.
     *
     * @return Estadísticas.
     */
    DashboardStatsResponse obtenerStats();
}