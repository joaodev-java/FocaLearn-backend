package com.focaAI.learningService.domain.dto;

import com.focaAI.learningService.domain.entity.Desafio;

import java.util.List;

public record TrilhaResponseDTO(
        Long id,
        String assunto,
        String titulo,
        List<ModuloDTO> modulos,
        List<Desafio> desafios
) {}