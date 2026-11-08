package com.focaAI.learningService.domain.repository;


import com.focaAI.learningService.domain.entity.Desafio;
import jakarta.persistence.Id;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DesafioRepository extends JpaRepository<Desafio, Id> {

}
