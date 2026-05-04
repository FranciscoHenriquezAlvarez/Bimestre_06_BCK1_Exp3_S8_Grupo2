package com.duoc.LearningPlatformValidation.repository;

import com.duoc.LearningPlatformValidation.model.Evaluacion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

// Repositorio para gestionar las evaluaciones en la base de datos
@Repository
public interface EvaluacionRepository extends JpaRepository<Evaluacion, Long> {

    // Busqueda de evaluaciones mediante el id del curso
    List<Evaluacion> findByCursoId(Long cursoId);
}
