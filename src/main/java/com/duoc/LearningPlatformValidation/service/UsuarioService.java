package com.duoc.LearningPlatformValidation.service;

import com.duoc.LearningPlatformValidation.dto.request.UsuarioRequestDTO;
import com.duoc.LearningPlatformValidation.dto.response.UsuarioResponseDTO;
import com.duoc.LearningPlatformValidation.model.Usuario;
import com.duoc.LearningPlatformValidation.repository.UsuarioRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;

import java.util.List;

// Servicio que contiene la logica de negocio para usuarios
@Service
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;

    // Inyeccion de repositorio por constructor
    public UsuarioService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    // Obtiene todos los usuarios y los convierte a DTO de respuesta
    public List<UsuarioResponseDTO> obtenerTodos() {
        return usuarioRepository.findAll().stream()
                .map(this::convertirAResponseDTO)
                .toList();
    }

    // Busca un usuario por su id y si no existe responde con error 404
    public UsuarioResponseDTO obtenerPorId(Long id) {
        return convertirAResponseDTO(buscarUsuarioPorId(id));
    }

    // Crea un usuario a partir de los datos recibidos en el DTO
    public UsuarioResponseDTO guardar(UsuarioRequestDTO usuarioDTO) {
        Usuario usuario = new Usuario();
        aplicarDatos(usuario, usuarioDTO);
        return convertirAResponseDTO(usuarioRepository.save(usuario));
    }

    // Actualiza solo un usuario existente para evitar crear registros nuevos por error
    public UsuarioResponseDTO actualizar(Long id, UsuarioRequestDTO usuarioDTO) {
        Usuario usuario = buscarUsuarioPorId(id);
        aplicarDatos(usuario, usuarioDTO);
        return convertirAResponseDTO(usuarioRepository.save(usuario));
    }

    // Elimina el usuario solo si existe para responder 404 cuando corresponda
    public void eliminar(Long id) {
        Usuario usuario = buscarUsuarioPorId(id);
        usuarioRepository.delete(usuario);
    }

    // Busca la entidad Usuario por id o lanza error 404 si no existe
    private Usuario buscarUsuarioPorId(Long id) {
        return usuarioRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Usuario no encontrado"));
    }

    // Asigna los datos del DTO a la entidad Usuario
    private void aplicarDatos(Usuario usuario, UsuarioRequestDTO usuarioDTO) {
        usuario.setNombre(usuarioDTO.getNombre());
        usuario.setCorreo(usuarioDTO.getCorreo());
        usuario.setContrasena(usuarioDTO.getContrasena());
        usuario.setRol(usuarioDTO.getRol());
    }

    // Convierte la entidad a DTO para no exponer datos internos
    private UsuarioResponseDTO convertirAResponseDTO(Usuario usuario) {
        return new UsuarioResponseDTO(
                usuario.getId(),
                usuario.getNombre(),
                usuario.getCorreo(),
                usuario.getRol()
        );
    }
}
