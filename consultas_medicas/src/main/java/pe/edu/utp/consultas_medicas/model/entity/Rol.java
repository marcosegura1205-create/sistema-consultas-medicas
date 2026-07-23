package pe.edu.utp.consultas_medicas.model.entity;

/**
 * Roles disponibles para el usuario.
 
 * Se almacenan como valores del dominio (ADMIN/RECEPCIONISTA) y se mapean a
 * autoridades Spring Security con el prefijo {@code ROLE_}.
 
 *
 * @author Sistema de Consultas Médicas
 * @version 1.0
 * @since 2026
 */
public enum Rol {

    /**
     * Administrador del sistema.
     */
    ADMIN,

    /**
     * Recepcionista del sistema.
     */
    RECEPCIONISTA,

    /**
     * Médico del sistema.
     */
    MEDICO
}


