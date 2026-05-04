package com.duoc.LearningPlatformValidation.dto.response;

// DTO utilizado para entregar los datos de un curso como respuesta del endpoint
public class CursoResponseDTO {

    private Long id;
    private String nombre;
    private String descripcion;
    private Long profesorId;
    private String profesorNombre;

    public CursoResponseDTO() {
    }

    public CursoResponseDTO(Long id, String nombre, String descripcion, Long profesorId, String profesorNombre) {
        this.id = id;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.profesorId = profesorId;
        this.profesorNombre = profesorNombre;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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

    public String getProfesorNombre() {
        return profesorNombre;
    }

    public void setProfesorNombre(String profesorNombre) {
        this.profesorNombre = profesorNombre;
    }
}
