package com.duoc.LearningPlatformValidation.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.time.LocalDate;

// DTO utilizado para recibir los datos necesarios al crear o actualizar una evaluacion
public class EvaluacionRequestDTO {

    @NotNull(message = "El id del curso es obligatorio")
    @Positive(message = "El id del curso debe ser mayor que cero")
    private Long cursoId;

    @NotBlank(message = "El nombre es obligatorio")
    private String nombre;

    @Positive(message = "El puntaje maximo debe ser mayor que cero")
    private int puntajeMaximo;

    @NotNull(message = "La fecha de aplicacion es obligatoria")
    private LocalDate fechaAplicacion;

    public EvaluacionRequestDTO() {
    }

    public EvaluacionRequestDTO(Long cursoId, String nombre, int puntajeMaximo, LocalDate fechaAplicacion) {
        this.cursoId = cursoId;
        this.nombre = nombre;
        this.puntajeMaximo = puntajeMaximo;
        this.fechaAplicacion = fechaAplicacion;
    }

    public Long getCursoId() {
        return cursoId;
    }

    public void setCursoId(Long cursoId) {
        this.cursoId = cursoId;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getPuntajeMaximo() {
        return puntajeMaximo;
    }

    public void setPuntajeMaximo(int puntajeMaximo) {
        this.puntajeMaximo = puntajeMaximo;
    }

    public LocalDate getFechaAplicacion() {
        return fechaAplicacion;
    }

    public void setFechaAplicacion(LocalDate fechaAplicacion) {
        this.fechaAplicacion = fechaAplicacion;
    }
}
