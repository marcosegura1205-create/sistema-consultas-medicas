package pe.edu.utp.consultas_medicas.service.impl;

import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pe.edu.utp.consultas_medicas.dto.request.UsuarioRequest;
import pe.edu.utp.consultas_medicas.dto.response.AuthResponse;
import pe.edu.utp.consultas_medicas.dto.response.UsuarioResponse;
import pe.edu.utp.consultas_medicas.exception.ResourceNotFoundException;
import pe.edu.utp.consultas_medicas.model.entity.Usuario;
import pe.edu.utp.consultas_medicas.security.jwt.JwtTokenProvider;
import pe.edu.utp.consultas_medicas.repository.UsuarioRepository;
import pe.edu.utp.consultas_medicas.service.UsuarioService;

import java.util.List;

/**
 * Implementación del servicio de usuarios.
 
 * Gestiona la autenticación mediante JWT y CRUD de usuarios.
 
 *
 * @author Sistema de Consultas Médicas
 * @version 1.0
 * @since 2026
 */
@Service
@Transactional
public class UsuarioServiceImpl implements UsuarioService {

    /**
     * Repositorio de usuarios.
     */
    private final UsuarioRepository usuarioRepository;

    /**
     * Proveedor de JWT.
     */
    private final JwtTokenProvider jwtTokenProvider;

    /**
     * Codificador BCrypt para validar contraseñas.
     */
    private final BCryptPasswordEncoder passwordEncoder;

    /**
     * Construye la implementación.
     *
     * @param usuarioRepository Repositorio.
     * @param jwtTokenProvider Proveedor de tokens.
     */
    public UsuarioServiceImpl(UsuarioRepository usuarioRepository, JwtTokenProvider jwtTokenProvider) {
        this.usuarioRepository = usuarioRepository;
        this.jwtTokenProvider = jwtTokenProvider;
        this.passwordEncoder = new BCryptPasswordEncoder();
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public AuthResponse login(String username, String password) {
        Usuario usuario = usuarioRepository.findByUsername(username)
                .orElseThrow(() -> new BadCredentialsException("Credenciales incorrectas"));

        if (usuario.getPassword() == null || !passwordEncoder.matches(password, usuario.getPassword())) {
            throw new BadCredentialsException("Credenciales incorrectas");
        }

        var authorities = usuario.getAuthorities();
        List<String> roles = authorities.stream().map(GrantedAuthority::getAuthority).toList();

        String token = jwtTokenProvider.generarToken(usuario.getUsername(), roles);

        return new AuthResponse(
                token,
                usuario.getUsername(),
                usuario.getNombre(),
                usuario.getApellido(),
                usuario.getEmail(),
                usuario.getRol() != null ? usuario.getRol().name() : null,
                roles
        );
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public List<UsuarioResponse> listarTodos() {
        return usuarioRepository.findAll().stream()
                .map(this::toResponse)
                .toList();
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public UsuarioResponse buscarPorId(Long id) {
        Usuario usuario = usuarioRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Usuario no encontrado con ID: " + id));
        return toResponse(usuario);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public UsuarioResponse crear(UsuarioRequest request) {
        // Validar username único
        if (usuarioRepository.findByUsername(request.getUsername()).isPresent()) {
            throw new org.springframework.security.access.AccessDeniedException("Ya existe un usuario con ese username");
        }

        Usuario usuario = new Usuario();
        usuario.setUsername(request.getUsername());
        usuario.setPassword(passwordEncoder.encode(request.getPassword()));
        usuario.setNombre(request.getNombre());
        usuario.setApellido(request.getApellido());
        usuario.setEmail(request.getEmail());
        usuario.setRol(request.getRol());
        usuario.setActivo(true);

        usuario = usuarioRepository.save(usuario);
        return toResponse(usuario);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public UsuarioResponse actualizar(Long id, UsuarioRequest request) {
        Usuario usuario = usuarioRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Usuario no encontrado con ID: " + id));

        // Validar username único (si cambió)
        if (!usuario.getUsername().equals(request.getUsername())
                && usuarioRepository.findByUsername(request.getUsername()).isPresent()) {
            throw new org.springframework.security.access.AccessDeniedException("Ya existe un usuario con ese username");
        }

        usuario.setUsername(request.getUsername());
        usuario.setNombre(request.getNombre());
        usuario.setApellido(request.getApellido());
        usuario.setEmail(request.getEmail());
        usuario.setRol(request.getRol());

        // Solo actualizar el estado activo si se envía explícitamente
        if (request.getActivo() != null) {
            usuario.setActivo(request.getActivo());
        }

        // Solo actualizar password si se proporciona una nueva
        if (request.getPassword() != null && !request.getPassword().isBlank()) {
            usuario.setPassword(passwordEncoder.encode(request.getPassword()));
        }

        usuario = usuarioRepository.save(usuario);
        return toResponse(usuario);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public UsuarioResponse cambiarPassword(Long id, String password) {
        Usuario usuario = usuarioRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Usuario no encontrado con ID: " + id));

        usuario.setPassword(passwordEncoder.encode(password));
        usuario = usuarioRepository.save(usuario);

        return toResponse(usuario);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public UsuarioResponse desactivar(Long id) {
        Usuario usuario = usuarioRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Usuario no encontrado con ID: " + id));

        usuario.setActivo(false);
        usuario = usuarioRepository.save(usuario);

        return toResponse(usuario);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public UsuarioResponse activar(Long id) {
        Usuario usuario = usuarioRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Usuario no encontrado con ID: " + id));

        usuario.setActivo(true);
        usuario = usuarioRepository.save(usuario);

        return toResponse(usuario);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void eliminar(Long id) {
        Usuario usuario = usuarioRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Usuario no encontrado con ID: " + id));
        usuarioRepository.delete(usuario);
    }

    /**
     * Convierte entidad a DTO de respuesta.
     *
     * @param usuario Entidad.
     * @return DTO.
     */
    private UsuarioResponse toResponse(Usuario usuario) {
        UsuarioResponse response = new UsuarioResponse();
        response.setId(usuario.getId());
        response.setUsername(usuario.getUsername());
        response.setNombre(usuario.getNombre());
        response.setApellido(usuario.getApellido());
        response.setEmail(usuario.getEmail());
        response.setRol(usuario.getRol());
        response.setActivo(usuario.getActivo());
        response.setCreadoEn(usuario.getCreadoEn());
        return response;
    }
}