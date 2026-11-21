package com.focaAI.learningService.domain.repository;


import com.focaAI.learningService.domain.entity.Trilha;
import jakarta.persistence.Id;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TrilhaRepository extends JpaRepository<Trilha, Id> {

    Trilha findByTitulo(String titulo);

    Trilha findByAssunto(String assunto);

    Trilha findByAssuntoIgnoreCase(String assunto);
}
