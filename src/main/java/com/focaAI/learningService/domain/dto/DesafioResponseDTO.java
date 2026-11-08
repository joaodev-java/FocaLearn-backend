package com.focaAI.learningService.domain.dto;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.focaAI.learningService.domain.entity.Trilha;

import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record DesafioResponseDTO(
        Long id,
        @JsonIgnore
        Trilha trilha,
        String tipo,
        String titulo,
        String dificuldade,
        String pergunta,
        String codigo,
        String correta,
        String dica,
        String explicacao,
        List<String> linhas,
        List<PistaDTO> pistas,
        List<String> causas
) {}