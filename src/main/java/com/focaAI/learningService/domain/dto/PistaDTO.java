package com.focaAI.learningService.domain.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public record PistaDTO(
        String id,
        @JsonProperty("nome")
        String nome,
        String tipo,
        String conteudo,
        String relevante
) { }
