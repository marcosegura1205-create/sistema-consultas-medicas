package pe.edu.utp.consultas_medicas.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import pe.edu.utp.consultas_medicas.dto.response.DashboardStatsResponse;
import pe.edu.utp.consultas_medicas.service.DashboardService;

/**
 * REST Controller para el dashboard.
 *
 * @author Sistema de Consultas Médicas
 * @version 1.0
 * @since 2026
 */
@RestController
@RequestMapping("/api/dashboard")
public class DashboardController {

    /**
     * Servicio de dashboard.
     */
    private final DashboardService dashboardService;

    /**
     * Constructor con inyección de dependencias.
     *
     * @param dashboardService Servicio de dashboard.
     */
    public DashboardController(DashboardService dashboardService) {
        this.dashboardService = dashboardService;
    }

    /**
     * Obtiene las estadísticas del dashboard.
     
     * Accesible por ADMIN y RECEPCIONISTA.
     
     *
     * @return Estadísticas.
     */
    @GetMapping("/stats")
    @PreAuthorize("hasAnyRole('ADMIN', 'RECEPCIONISTA', 'MEDICO')")
    public ResponseEntity<DashboardStatsResponse> stats() {
        return ResponseEntity.ok(dashboardService.obtenerStats());
    }
}