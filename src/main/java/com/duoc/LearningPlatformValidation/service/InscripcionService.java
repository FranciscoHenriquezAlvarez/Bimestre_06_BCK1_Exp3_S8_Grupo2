package com.duoc.LearningPlatformValidation.service;

import com.duoc.LearningPlatformValidation.dto.request.InscripcionRequestDTO;
import com.duoc.LearningPlatformValidation.dto.response.InscripcionResponseDTO;
import com.duoc.LearningPlatformValidation.model.Curso;
import com.duoc.LearningPlatformValidation.model.Inscripcion;
import com.duoc.LearningPlatformValidation.model.Usuario;
import com.duoc.LearningPlatformValidation.repository.UsuarioRepository;
import com.duoc.LearningPlatformValidation.repository.CursoRepository;
import com.duoc.LearningPlatformValidation.repository.InscripcionRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDate;
import java.util.List;

// Servicio que contiene la logica de negocio para inscripciones
@Service
public class InscripcionService {

    private final InscripcionRepository inscripcionRepository;
    private final CursoRepository cursoRepository;
    private final UsuarioRepository usuarioRepository;

    // Inyeccion de repositorios por constructor
    public InscripcionService(InscripcionRepository inscripcionRepository,
                              CursoRepository cursoRepository,
                              UsuarioRepository usuarioRepository) {
        this.inscripcionRepository = inscripcionRepository;
        this.cursoRepository = cursoRepository;
        this.usuarioRepository = usuarioRepository;
    }

    // Valida primero que el curso exista antes de listar sus inscripciones
    public List<InscripcionResponseDTO> obtenerPorCurso(Long cursoId) {
        buscarCursoPorId(cursoId);
        return inscripcionRepository.findByCursoId(cursoId).stream()
                .map(this::convertirAResponseDTO)
                .toList();
    }

    // Guarda la inscripcion solo si existe el curso y el estudiante
    public InscripcionResponseDTO guardar(InscripcionRequestDTO inscripcionDTO) {
        if (inscripcionDTO.getCursoId() == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "El curso es obligatorio");
        }
        if (inscripcionDTO.getEstudianteId() == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "El estudiante es obligatorio");
        }

        Curso curso = buscarCursoPorId(inscripcionDTO.getCursoId());
        Usuario estudiante = buscarEstudianteValido(inscripcionDTO.getEstudianteId());

        Inscripcion inscripcion = new Inscripcion();
        // Asigna las entidades relacionadas para guardar las llaves foraneas
        inscripcion.setCurso(curso);
        inscripcion.setEstudiante(estudiante);
        // Usa la fecha recibida o asigna la fecha actual si no fue informada
        inscripcion.setFechaInscripcion(
                inscripcionDTO.getFechaInscripcion() != null
                        ? inscripcionDTO.getFechaInscripcion()
                        : LocalDate.now()
        );

        return convertirAResponseDTO(inscripcionRepository.save(inscripcion));
    }

    // Elimina la inscripcion solo si existe para responder 404 cuando corresponda
    public void eliminar(Long id) {
        Inscripcion inscripcion = inscripcionRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Inscripcion no encontrada"));
        inscripcionRepository.delete(inscripcion);
    }

    // Busca la entidad curso por id o lanza error 404 si no existe
    private Curso buscarCursoPorId(Long cursoId) {
        return cursoRepository.findById(cursoId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Curso no encontrado"));
    }

    // Valida que el estudiante exista y tenga rol estudiante
    private Usuario buscarEstudianteValido(Long estudianteId) {
        Usuario estudiante = usuarioRepository.findById(estudianteId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.BAD_REQUEST, "El estudiante no es valido"));

        // Comprueba que el usuario tenga rol estudiante para poder inscribirse
        if (estudiante.getRol() == null || !estudiante.getRol().equalsIgnoreCase("estudiante")) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "El estudiante no tiene rol estudiante");
        }

        return estudiante;
    }

    // Convierte la entidad a DTO para no exponer datos internos
    private InscripcionResponseDTO convertirAResponseDTO(Inscripcion inscripcion) {
        return new InscripcionResponseDTO(
                inscripcion.getId(),
                inscripcion.getCurso().getId(),
                inscripcion.getCurso().getNombre(),
                inscripcion.getEstudiante().getId(),
                inscripcion.getEstudiante().getNombre(),
                inscripcion.getFechaInscripcion()
        );
    }
}
