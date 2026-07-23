package pe.edu.utp.consultas_medicas.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import pe.edu.utp.consultas_medicas.model.entity.HorarioMedico;
import pe.edu.utp.consultas_medicas.model.entity.Medico;
import pe.edu.utp.consultas_medicas.model.entity.Rol;
import pe.edu.utp.consultas_medicas.model.entity.Usuario;
import pe.edu.utp.consultas_medicas.repository.MedicoRepository;
import pe.edu.utp.consultas_medicas.repository.UsuarioRepository;


import java.time.LocalDateTime;

/**
 * Inicializador de datos.
 
 * Al iniciar la aplicación, inserta usuarios base si no existen en la tabla.
 
 *
 * @author Sistema de Consultas Médicas
 * @version 1.0
 * @since 2026
 */
@Configuration
public class DataInitializer {

    /**
     * Inserta usuarios ADMIN y RECEPCIONISTA si no existen.
     *
     * @param usuarioRepository Repositorio de usuarios.
     * @return Bean de {@link CommandLineRunner}.
     */
    @Bean
    public CommandLineRunner initData(UsuarioRepository usuarioRepository, MedicoRepository medicoRepository) {
        return args -> {

            BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

            if (!usuarioRepository.existsByUsername("admin")) {
                Usuario admin = new Usuario();
                admin.setUsername("admin");
                admin.setPassword(encoder.encode("123456"));
                admin.setNombre("Admin");
                admin.setApellido("Sistema");
                admin.setEmail("admin@medconsultas.local");
                admin.setRol(Rol.ADMIN);
                admin.setActivo(true);
                admin.setCreadoEn(LocalDateTime.now());
                usuarioRepository.save(admin);
            }

            if (!usuarioRepository.existsByUsername("recepcion")) {
                Usuario recep = new Usuario();
                recep.setUsername("recepcion");
                recep.setPassword(encoder.encode("123456"));
                recep.setNombre("Recepcion");
                recep.setApellido("Sistema");
                recep.setEmail("recepcion@medconsultas.local");
                recep.setRol(Rol.RECEPCIONISTA);
                recep.setActivo(true);
                recep.setCreadoEn(LocalDateTime.now());
                usuarioRepository.save(recep);
            }

            // Nota: agregar MEDICO requiere que la columna usuarios.rol en la BD acepte ese nuevo valor.
            // Si la BD actual tiene un CHECK/limit/enum restringido, la inserción fallará.
            // Por eso el usuario base MEDICO se crea solo si no hay restricción.
            // Si al correr tests falla, crear el rol MEDICO manualmente en la BD o ajustar el esquema.
            if (!usuarioRepository.existsByUsername("medico")) {
                Usuario medico = new Usuario();
                medico.setUsername("medico");
                medico.setPassword(encoder.encode("123456"));
                medico.setNombre("Medico");
                medico.setApellido("Sistema");
                medico.setEmail("medico@medconsultas.local");
                medico.setRol(Rol.MEDICO);
                medico.setActivo(true);
                medico.setCreadoEn(LocalDateTime.now());

                // Evitar que falle el arranque si la BD no soporta el nuevo valor de rol.
                try {
                    usuarioRepository.save(medico);
                } catch (Exception ex) {
                    // si la BD no soporta el nuevo rol, igual no bloqueamos el arranque.
                }
            }

          // Insertar médico de dominio (para que /api/medicos y la vista frontend muestre datos)
            if (medicoRepository.findByColegiatura("UTP-0001").isEmpty()) {
                Medico m = new Medico();
                m.setNombre("Carlos");
                m.setApellido("López");
                m.setEspecialidad("Medicina General");
                m.setColegiatura("UTP-0001");
                m.setTelefono("999999999");
                m.setEmail("carlos.lopez@medconsultas.local");
                m.setActivo(true);
                m.setCreadoEn(LocalDateTime.now());

                // Vincular con el usuario "medico" para login y para /mis-citas, /pagos
                usuarioRepository.findByUsername("medico").ifPresent(m::setUsuario);

                // Lunes 08:00-12:00
                HorarioMedico h1 = new HorarioMedico();
                h1.setDiaSemana(HorarioMedico.DiaSemana.LUNES);
                h1.setHoraInicio(java.time.LocalTime.of(8, 0));
                h1.setHoraFin(java.time.LocalTime.of(12, 0));
                h1.setActivo(true);
                h1.setMedico(m);

                // Martes 14:00-18:00
                HorarioMedico h2 = new HorarioMedico();
                h2.setDiaSemana(HorarioMedico.DiaSemana.MARTES);
                h2.setHoraInicio(java.time.LocalTime.of(14, 0));
                h2.setHoraFin(java.time.LocalTime.of(18, 0));
                h2.setActivo(true);
                h2.setMedico(m);

                m.getHorarios().add(h1);
                m.getHorarios().add(h2);

                medicoRepository.save(m);
            }

        };
    }
}

