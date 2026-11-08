package com.focaAI.learningService.domain.dto;

import java.util.List;

public record TrilhaResponseDTO(
        Long id,
        String assunto,
        String titulo,
        List<ModuloDTO> modulos,
        List<DesafioResponseDTO> desafios
) {}