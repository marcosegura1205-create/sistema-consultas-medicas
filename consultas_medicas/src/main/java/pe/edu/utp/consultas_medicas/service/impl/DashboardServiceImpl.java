package pe.edu.utp.consultas_medicas.service.impl;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pe.edu.utp.consultas_medicas.dto.response.DashboardStatsResponse;
import pe.edu.utp.consultas_medicas.repository.CitaRepository;
import pe.edu.utp.consultas_medicas.repository.MedicoRepository;
import pe.edu.utp.consultas_medicas.repository.PacienteRepository;
import pe.edu.utp.consultas_medicas.repository.UsuarioRepository;
import pe.edu.utp.consultas_medicas.service.DashboardService;

import java.time.LocalDate;

/**
 * Implementación del servicio de dashboard.
 *
 * @author Sistema de Consultas Médicas
 * @version 1.0
 * @since 2026
 */
@Service
@Transactional(readOnly = true)
public class DashboardServiceImpl implements DashboardService {

    /**
     * Repositorio de citas.
     */
    private final CitaRepository citaRepository;

    /**
     * Repositorio de pacientes.
     */
    private final PacienteRepository pacienteRepository;

    /**
     * Repositorio de médicos.
     */
    private final MedicoRepository medicoRepository;

    /**
     * Repositorio de usuarios.
     */
    private final UsuarioRepository usuarioRepository;

    /**
     * Constructor con inyección de dependencias.
     *
     * @param citaRepository    Repositorio de citas.
     * @param pacienteRepository Repositorio de pacientes.
     * @param medicoRepository  Repositorio de médicos.
     * @param usuarioRepository  Repositorio de usuarios.
     */
    public DashboardServiceImpl(CitaRepository citaRepository,
                            PacienteRepository pacienteRepository,
                            MedicoRepository medicoRepository,
                            UsuarioRepository usuarioRepository) {
        this.citaRepository = citaRepository;
        this.pacienteRepository = pacienteRepository;
        this.medicoRepository = medicoRepository;
        this.usuarioRepository = usuarioRepository;
    }

    /**
     * Obtiene las estadísticas del dashboard.
     *
     * @return Estadísticas.
     */
    @Override
    public DashboardStatsResponse obtenerStats() {
        DashboardStatsResponse stats = new DashboardStatsResponse();

        stats.setTotalPacientes(pacienteRepository.count());
        stats.setTotalMedicos(medicoRepository.findByActivoTrue().stream().count());
        stats.setTotalCitas(citaRepository.count());
        stats.setCitasHoy((long) citaRepository.findCitasDeHoy(LocalDate.now()).size());
        stats.setUsuariosRegistrados(usuarioRepository.count());

        return stats;
    }
}