package pe.edu.utp.consultas_medicas.dto.response;

/**
 * DTO para las estadísticas del dashboard.
 *
 * @author Sistema de Consultas Médicas
 * @version 1.0
 * @since 2026
 */
public class DashboardStatsResponse {

    /**
     * Total de pacientes registrados.
     */
    private Long totalPacientes;

    /**
     * Total de médicos activos.
     */
    private Long totalMedicos;

    /**
     * Total de citas (todas).
     */
    private Long totalCitas;

    /**
     * Citas programadas para hoy.
     */
    private Long citasHoy;

    /**
     * Total de usuarios registrados.
     */
    private Long usuariosRegistrados;

    /**
     * Construye el DTO.
     */
    public DashboardStatsResponse() {
    }

    // Getters y setters

    public Long getTotalPacientes() {
        return totalPacientes;
    }

    public void setTotalPacientes(Long totalPacientes) {
        this.totalPacientes = totalPacientes;
    }

    public Long getTotalMedicos() {
        return totalMedicos;
    }

    public void setTotalMedicos(Long totalMedicos) {
        this.totalMedicos = totalMedicos;
    }

    public Long getTotalCitas() {
        return totalCitas;
    }

    public void setTotalCitas(Long totalCitas) {
        this.totalCitas = totalCitas;
    }

    public Long getCitasHoy() {
        return citasHoy;
    }

    public void setCitasHoy(Long citasHoy) {
        this.citasHoy = citasHoy;
    }

    public Long getUsuariosRegistrados() {
        return usuariosRegistrados;
    }

    public void setUsuariosRegistrados(Long usuariosRegistrados) {
        this.usuariosRegistrados = usuariosRegistrados;
    }
}