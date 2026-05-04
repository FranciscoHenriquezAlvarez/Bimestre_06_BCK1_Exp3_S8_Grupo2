package com.duoc.LearningPlatformValidation.service;

import com.duoc.LearningPlatformValidation.dto.request.EvaluacionRequestDTO;
import com.duoc.LearningPlatformValidation.dto.response.EvaluacionResponseDTO;
import com.duoc.LearningPlatformValidation.model.Curso;
import com.duoc.LearningPlatformValidation.model.Evaluacion;
import com.duoc.LearningPlatformValidation.repository.CursoRepository;
import com.duoc.LearningPlatformValidation.repository.EvaluacionRepository;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

// Servicio que contiene la logica de negocio para evaluaciones
@Service
public class EvaluacionService {

    private final EvaluacionRepository evaluacionRepository;
    private final CursoRepository cursoRepository;

    // Inyeccion de repositorios por constructor
    public EvaluacionService(EvaluacionRepository evaluacionRepository, CursoRepository cursoRepository) {
        this.evaluacionRepository = evaluacionRepository;
        this.cursoRepository = cursoRepository;
    }

    // Obtiene todas las evaluaciones y las convierte a DTO de respuesta
    public List<EvaluacionResponseDTO> obtenerTodas() {
        return evaluacionRepository.findAll().stream()
                .map(this::convertirAResponseDTO)
                .toList();
    }

    // Busca una evaluacion por su id y si no existe responde con error 404
    public EvaluacionResponseDTO obtenerPorId(Long id) {
        return convertirAResponseDTO(buscarEvaluacionPorId(id));
    }

    // Valida primero que el curso exista antes de listar sus evaluaciones
    public List<EvaluacionResponseDTO> obtenerPorCurso(Long cursoId) {
        buscarCursoPorId(cursoId);
        return evaluacionRepository.findByCursoId(cursoId).stream()
                .map(this::convertirAResponseDTO)
                .toList();
    }

    // Guarda la evaluacion solo si el curso y los datos requeridos son validos
    public EvaluacionResponseDTO guardar(EvaluacionRequestDTO evaluacionDTO) {
        Curso curso = buscarCursoPorId(validarCursoId(evaluacionDTO.getCursoId()));
        validarDatosEvaluacion(evaluacionDTO);

        Evaluacion evaluacion = new Evaluacion();
        aplicarDatos(evaluacion, evaluacionDTO, curso);
        return convertirAResponseDTO(evaluacionRepository.save(evaluacion));
    }

    // Actualiza la evaluacion existente manteniendo la relacion correcta con el curso
    public EvaluacionResponseDTO actualizar(Long id, EvaluacionRequestDTO evaluacionDTO) {
        Evaluacion evaluacion = buscarEvaluacionPorId(id);
        Curso curso = buscarCursoPorId(validarCursoId(evaluacionDTO.getCursoId()));
        validarDatosEvaluacion(evaluacionDTO);

        aplicarDatos(evaluacion, evaluacionDTO, curso);
        return convertirAResponseDTO(evaluacionRepository.save(evaluacion));
    }

    // Elimina la evaluacion solo si existe para responder 404 cuando corresponda
    public void eliminar(Long id) {
        Evaluacion evaluacion = buscarEvaluacionPorId(id);
        evaluacionRepository.delete(evaluacion);
    }

    // Valida que el id del curso venga informado en el DTO
    private Long validarCursoId(Long cursoId) {
        if (cursoId == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "El curso es obligatorio");
        }
        return cursoId;
    }

    // Busca la entidad Curso por id o lanza error 404 si no existe
    private Curso buscarCursoPorId(Long cursoId) {
        return cursoRepository.findById(cursoId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Curso no encontrado"));
    }

    // Busca la entidad Evaluacion por id o lanza error 404 si no existe
    private Evaluacion buscarEvaluacionPorId(Long id) {
        return evaluacionRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Evaluacion no encontrada"));
    }

    // Valida los datos obligatorios de la evaluacion
    private void validarDatosEvaluacion(EvaluacionRequestDTO evaluacionDTO) {
        if (evaluacionDTO.getNombre() == null || evaluacionDTO.getNombre().isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "El nombre de la evaluacion es obligatorio");
        }
        if (evaluacionDTO.getPuntajeMaximo() <= 0) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "El puntaje maximo debe ser mayor que 0");
        }
        if (evaluacionDTO.getFechaAplicacion() == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "La fecha de aplicacion es obligatoria");
        }
    }

    private void aplicarDatos(Evaluacion evaluacion, EvaluacionRequestDTO evaluacionDTO, Curso curso) {
        // Asigna la entidad relacionada para que JPA cree la llave foranea
        evaluacion.setCurso(curso);
        evaluacion.setNombre(evaluacionDTO.getNombre());
        evaluacion.setPuntajeMaximo(evaluacionDTO.getPuntajeMaximo());
        evaluacion.setFechaAplicacion(evaluacionDTO.getFechaAplicacion());
    }

    // Convierte la entidad a DTO para no exponer datos internos
    private EvaluacionResponseDTO convertirAResponseDTO(Evaluacion evaluacion) {
        return new EvaluacionResponseDTO(
                evaluacion.getId(),
                evaluacion.getCurso().getId(),
                evaluacion.getCurso().getNombre(),
                evaluacion.getNombre(),
                evaluacion.getPuntajeMaximo(),
                evaluacion.getFechaAplicacion()
        );
    }
}
