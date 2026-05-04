package com.duoc.LearningPlatformValidation.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

// DTO utilizado para recibir los datos necesarios al crear o actualizar un curso
public class CursoRequestDTO {

    @NotBlank(message = "El nombre es obligatorio")
    private String nombre;

    @NotBlank(message = "La descripcion es obligatoria")
    private String descripcion;

    @NotNull(message = "El id del profesor es obligatorio")
    @Positive(message = "El id del profesor debe ser mayor que cero")
    private Long profesorId;

    public CursoRequestDTO() {
    }

    public CursoRequestDTO(String nombre, String descripcion, Long profesorId) {
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.profesorId = profesorId;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public Long getProfesorId() {
        return profesorId;
    }

    public void setProfesorId(Long profesorId) {
        this.profesorId = profesorId;
    }
}
