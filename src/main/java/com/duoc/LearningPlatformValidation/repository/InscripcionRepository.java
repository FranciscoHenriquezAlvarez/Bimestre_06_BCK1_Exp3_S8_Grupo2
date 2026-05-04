package com.duoc.LearningPlatformValidation.repository;

import com.duoc.LearningPlatformValidation.model.Inscripcion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

// Repositorio para gestionar las inscripciones en la base de datos
@Repository
public interface InscripcionRepository extends JpaRepository<Inscripcion, Long> {

    // Busqueda de inscripciones mediante el id del curso
    List<Inscripcion> findByCursoId(Long cursoId);

}
