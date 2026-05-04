package com.duoc.LearningPlatformValidation.service;

import com.duoc.LearningPlatformValidation.dto.request.CursoRequestDTO;
import com.duoc.LearningPlatformValidation.dto.response.CursoResponseDTO;
import com.duoc.LearningPlatformValidation.model.Curso;
import com.duoc.LearningPlatformValidation.model.Usuario;
import com.duoc.LearningPlatformValidation.repository.CursoRepository;
import com.duoc.LearningPlatformValidation.repository.UsuarioRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

// Servicio que contiene la logica de negocio para cursos
@Service
public class CursoService {

    private final CursoRepository cursoRepository;
    private final UsuarioRepository usuarioRepository;

    // Inyeccion de repositorios por constructor
    public CursoService(CursoRepository cursoRepository, UsuarioRepository usuarioRepository) {
        this.cursoRepository = cursoRepository;
        this.usuarioRepository = usuarioRepository;
    }

    // Obtiene todos los cursos y los convierte a DTO de respuesta
    public List<CursoResponseDTO> obtenerTodos() {
        return cursoRepository.findAll().stream()
                .map(this::convertirAResponseDTO)
                .toList();
    }

    // Busca un curso por su id y si no existe responde con error 404
    public CursoResponseDTO obtenerPorId(Long id) {
        return convertirAResponseDTO(buscarCursoPorId(id));
    }

    // Crea un curso validando que tenga un profesor asociado
    public CursoResponseDTO guardar(CursoRequestDTO cursoDTO) {
        Usuario profesor = buscarProfesorValido(cursoDTO.getProfesorId());
        Curso curso = new Curso();
        aplicarDatos(curso, cursoDTO, profesor);
        return convertirAResponseDTO(cursoRepository.save(curso));
    }

    // Actualiza un curso existente validando el profesor recibido
    public CursoResponseDTO actualizar(Long id, CursoRequestDTO cursoDTO) {
        Curso curso = buscarCursoPorId(id);
        Usuario profesor = buscarProfesorValido(cursoDTO.getProfesorId());
        aplicarDatos(curso, cursoDTO, profesor);
        return convertirAResponseDTO(cursoRepository.save(curso));
    }

    // Elimina el curso solo si existe para responder 404 cuando corresponda
    public void eliminar(Long id) {
        Curso curso = buscarCursoPorId(id);
        cursoRepository.delete(curso);
    }

    // Busca la entidad curso por id o lanza error 404 si no existe
    private Curso buscarCursoPorId(Long id) {
        return cursoRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Curso no encontrado"));
    }

    // Valida que el profesor exista y tenga rol profesor
    private Usuario buscarProfesorValido(Long profesorId) {
        if (profesorId == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "El profesor es obligatorio");
        }

        Usuario profesor = usuarioRepository.findById(profesorId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.BAD_REQUEST, "El profesor no es valido"));

        // Comprueba que el usuario tenga rol profesor para poder crear el curso
        if (profesor.getRol() == null || !profesor.getRol().equalsIgnoreCase("profesor")) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "El profesor no tiene rol profesor");
        }

        return profesor;
    }

    // Asigna los datos del DTO a la entidad curso
    private void aplicarDatos(Curso curso, CursoRequestDTO cursoDTO, Usuario profesor) {
        curso.setNombre(cursoDTO.getNombre());
        curso.setDescripcion(cursoDTO.getDescripcion());
        // Asigna la entidad relacionada para que JPA cree la llave foranea
        curso.setProfesor(profesor);
    }

    // Convierte la entidad a DTO para no exponer datos internos
    private CursoResponseDTO convertirAResponseDTO(Curso curso) {
        Long profesorId = curso.getProfesor() != null ? curso.getProfesor().getId() : null;
        String profesorNombre = curso.getProfesor() != null ? curso.getProfesor().getNombre() : null;

        return new CursoResponseDTO(
                curso.getId(),
                curso.getNombre(),
                curso.getDescripcion(),
                profesorId,
                profesorNombre
        );
    }
}
