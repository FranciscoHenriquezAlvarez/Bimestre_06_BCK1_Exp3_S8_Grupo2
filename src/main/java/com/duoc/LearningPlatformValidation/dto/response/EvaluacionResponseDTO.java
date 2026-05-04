package com.duoc.LearningPlatformValidation.dto.response;

import java.time.LocalDate;

// DTO utilizado para entregar los datos de una evaluacion como respuesta del endpoint
public class EvaluacionResponseDTO {

    private Long id;
    private Long cursoId;
    private String cursoNombre;
    private String nombre;
    private int puntajeMaximo;
    private LocalDate fechaAplicacion;

    public EvaluacionResponseDTO() {
    }

    public EvaluacionResponseDTO(Long id, Long cursoId, String cursoNombre, String nombre,
                                 int puntajeMaximo, LocalDate fechaAplicacion) {
        this.id = id;
        this.cursoId = cursoId;
        this.cursoNombre = cursoNombre;
        this.nombre = nombre;
        this.puntajeMaximo = puntajeMaximo;
        this.fechaAplicacion = fechaAplicacion;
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
