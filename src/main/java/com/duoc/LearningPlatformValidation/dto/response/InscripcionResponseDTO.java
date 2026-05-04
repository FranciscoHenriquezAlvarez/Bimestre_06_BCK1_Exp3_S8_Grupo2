package com.duoc.LearningPlatformValidation.dto.response;

import java.time.LocalDate;

// DTO utilizado para entregar los datos de una inscripcion como respuesta del endpoint
public class InscripcionResponseDTO {

    private Long id;
    private Long cursoId;
    private String cursoNombre;
    private Long estudianteId;
    private String estudianteNombre;
    private LocalDate fechaInscripcion;

    public InscripcionResponseDTO() {
    }

    public InscripcionResponseDTO(Long id, Long cursoId, String cursoNombre, Long estudianteId,
                                  String estudianteNombre, LocalDate fechaInscripcion) {
        this.id = id;
        this.cursoId = cursoId;
        this.cursoNombre = cursoNombre;
        this.estudianteId = estudianteId;
        this.estudianteNombre = estudianteNombre;
        this.fechaInscripcion = fechaInscripcion;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getCursoId() {
        return cursoId;
    }

    public void setCursoId(Long cursoId) {
        this.cursoId = cursoId;
    }

    public String getCursoNombre() {
        return cursoNombre;
    }

    public void setCursoNombre(String cursoNombre) {
        this.cursoNombre = cursoNombre;
    }

    public Long getEstudianteId() {
        return estudianteId;
    }

    public void setEstudianteId(Long estudianteId) {
        this.estudianteId = estudianteId;
    }

    public String getEstudianteNombre() {
        return estudianteNombre;
    }

    public void setEstudianteNombre(String estudianteNombre) {
        this.estudianteNombre = estudianteNombre;
    }

    public LocalDate getFechaInscripcion() {
        return fechaInscripcion;
    }

    public void setFechaInscripcion(LocalDate fechaInscripcion) {
        this.fechaInscripcion = fechaInscripcion;
    }
}
