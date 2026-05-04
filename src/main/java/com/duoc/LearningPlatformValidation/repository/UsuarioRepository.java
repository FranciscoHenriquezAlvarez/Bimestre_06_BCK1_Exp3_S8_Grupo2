package com.duoc.LearningPlatformValidation.repository;

import com.duoc.LearningPlatformValidation.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

// Repositorio para gestionar los usuarios en la base de datos
@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
    
}
