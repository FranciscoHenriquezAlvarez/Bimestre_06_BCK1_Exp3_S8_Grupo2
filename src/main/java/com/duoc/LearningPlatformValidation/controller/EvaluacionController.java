package com.duoc.LearningPlatformValidation.controller;

import com.duoc.LearningPlatformValidation.dto.request.EvaluacionRequestDTO;
import com.duoc.LearningPlatformValidation.dto.response.EvaluacionResponseDTO;
import com.duoc.LearningPlatformValidation.service.EvaluacionService;
import jakarta.validation.Valid;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/evaluaciones")
public class EvaluacionController {

    // Inyeccion del servicio por constructor
    private final EvaluacionService evaluacionService;

    public EvaluacionController(EvaluacionService evaluacionService) {
        this.evaluacionService = evaluacionService;
    }

    // DTO como entrada para crear la evaluacion
    @PostMapping
    public ResponseEntity<EvaluacionResponseDTO> crear(@Valid @RequestBody EvaluacionRequestDTO evaluacionDTO) {
        return ResponseEntity.status(HttpStatus.CREATED).body(evaluacionService.guardar(evaluacionDTO));
    }

    // DTO como respuesta del endpoint
    @GetMapping
    public ResponseEntity<List<EvaluacionResponseDTO>> listar() {
        return ResponseEntity.ok(evaluacionService.obtenerTodas());
    }

    @GetMapping("/{id}")
    public ResponseEntity<EvaluacionResponseDTO> obtener(@PathVariable Long id) {
        return ResponseEntity.ok(evaluacionService.obtenerPorId(id));
    }

    @GetMapping("/curso/{cursoId}")
    public ResponseEntity<List<EvaluacionResponseDTO>> obtenerPorCurso(@PathVariable Long cursoId) {
        return ResponseEntity.ok(evaluacionService.obtenerPorCurso(cursoId));
    }

    // DTO como entrada para actualizar la evaluacion
    @PutMapping("/{id}")
    public ResponseEntity<EvaluacionResponseDTO> actualizar(@PathVariable Long id,
                                                            @Valid @RequestBody EvaluacionRequestDTO evaluacionDTO) {
        return ResponseEntity.ok(evaluacionService.actualizar(id, evaluacionDTO));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        evaluacionService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
