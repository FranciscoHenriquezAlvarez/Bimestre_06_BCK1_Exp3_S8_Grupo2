package com.duoc.LearningPlatformValidation.controller;

import com.duoc.LearningPlatformValidation.dto.request.InscripcionRequestDTO;
import com.duoc.LearningPlatformValidation.dto.response.InscripcionResponseDTO;
import com.duoc.LearningPlatformValidation.service.InscripcionService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/inscripciones")
public class InscripcionController {

    // Inyeccion del servicio por constructor
    private final InscripcionService inscripcionService;

    public InscripcionController(InscripcionService inscripcionService) {
        this.inscripcionService = inscripcionService;
    }

    // DTO como respuesta del endpoint
    @GetMapping("/curso/{cursoId}")
    public ResponseEntity<List<InscripcionResponseDTO>> obtenerPorCurso(@PathVariable Long cursoId) {
        return ResponseEntity.ok(inscripcionService.obtenerPorCurso(cursoId));
    }

    // DTO como entrada para crear la inscripcion
    @PostMapping
    public ResponseEntity<InscripcionResponseDTO> crear(@Valid @RequestBody InscripcionRequestDTO inscripcionDTO) {
        return ResponseEntity.status(HttpStatus.CREATED).body(inscripcionService.guardar(inscripcionDTO));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        inscripcionService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
