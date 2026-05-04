package com.duoc.LearningPlatformValidation.repository;

import com.duoc.LearningPlatformValidation.model.Curso;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

// Repositorio para gestionar los cursos en la base de datos
@Repository
public interface CursoRepository extends JpaRepository<Curso, Long> {
}
