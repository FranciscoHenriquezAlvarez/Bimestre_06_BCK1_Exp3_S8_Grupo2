package com.duoc.LearningPlatformValidation.model;

import jakarta.persistence.*;
import java.time.LocalDate;

// Entidad que representa una inscripcion dentro del sistema
@Entity
public class Inscripcion {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Relacion entre inscripcion y curso mediante curso_id
    @ManyToOne
    @JoinColumn(name = "curso_id")
    private Curso curso;

    // Relacion entre inscripcion y usuario mediante estudiante_id
    @ManyToOne
    @JoinColumn(name = "estudiante_id")
    private Usuario estudiante;

    private LocalDate fechaInscripcion;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Curso getCurso() {
        return curso;
    }

    public void setCurso(Curso curso) {
        this.curso = curso;
    }

    public Usuario getEstudiante() {
        return estudiante;
    }

    public void setEstudiante(Usuario estudiante) {
        this.estudiante = estudiante;
    }

    public LocalDate getFechaInscripcion() {
        return fechaInscripcion;
    }

    public void setFechaInscripcion(LocalDate fechaInscripcion) {
        this.fechaInscripcion = fechaInscripcion;
    }
}
