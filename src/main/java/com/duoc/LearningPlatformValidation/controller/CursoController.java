package com.duoc.LearningPlatformValidation.controller;

import com.duoc.LearningPlatformValidation.dto.request.CursoRequestDTO;
import com.duoc.LearningPlatformValidation.dto.response.CursoResponseDTO;
import com.duoc.LearningPlatformValidation.service.CursoService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cursos")
public class CursoController {

    // Inyeccion del servicio por constructor
    private final CursoService cursoService;

    public CursoController(CursoService cursoService) {
        this.cursoService = cursoService;
    }

    // DTO como respuesta del endpoint
    @GetMapping
    public ResponseEntity<List<CursoResponseDTO>> listar() {
        return ResponseEntity.ok(cursoService.obtenerTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<CursoResponseDTO> obtenerPorId(@PathVariable Long id) {
        return ResponseEntity.ok(cursoService.obtenerPorId(id));
    }

    // DTO como entrada para crear el curso
    @PostMapping
    public ResponseEntity<CursoResponseDTO> crear(@Valid @RequestBody CursoRequestDTO cursoDTO) {
        return ResponseEntity.status(HttpStatus.CREATED).body(cursoService.guardar(cursoDTO));
    }

    // DTO como entrada para actualizar el curso
    @PutMapping("/{id}")
    public ResponseEntity<CursoResponseDTO> actualizar(@PathVariable Long id,
                                                       @Valid @RequestBody CursoRequestDTO cursoDTO) {
        return ResponseEntity.ok(cursoService.actualizar(id, cursoDTO));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        cursoService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
