package com.duoc.LearningPlatformValidation.dto.request;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.time.LocalDate;

// DTO utilizado para recibir los datos necesarios al crear o actualizar una inscripcion
public class InscripcionRequestDTO {

    @NotNull(message = "El id del curso es obligatorio")
    @Positive(message = "El id del curso debe ser mayor que cero")
    private Long cursoId;

    @NotNull(message = "El id del estudiante es obligatorio")
    @Positive(message = "El id del estudiante debe ser mayor que cero")
    private Long estudianteId;

    private LocalDate fechaInscripcion;

    public InscripcionRequestDTO() {
    }

    public InscripcionRequestDTO(Long cursoId, Long estudianteId, LocalDate fechaInscripcion) {
        this.cursoId = cursoId;
        this.estudianteId = estudianteId;
        this.fechaInscripcion = fechaInscripcion;
    }

    public Long getCursoId() {
        return cursoId;
    }

    public void setCursoId(Long cursoId) {
        this.cursoId = cursoId;
    }

    public Long getEstudianteId() {
        return estudianteId;
    }

    public void setEstudianteId(Long estudianteId) {
        this.estudianteId = estudianteId;
    }

    public LocalDate getFechaInscripcion() {
        return fechaInscripcion;
    }

    public void setFechaInscripcion(LocalDate fechaInscripcion) {
        this.fechaInscripcion = fechaInscripcion;
    }
}
