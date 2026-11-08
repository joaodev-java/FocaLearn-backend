package com.focaAI.learningService.infraestructure.web.mapper;

import com.focaAI.learningService.domain.dto.TrilhaResponseDTO;
import com.focaAI.learningService.domain.entity.Trilha;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

import java.util.List;

@Mapper(componentModel = "spring", unmappedSourcePolicy = ReportingPolicy.IGNORE)
public interface TrilhaMapper {

    Trilha trilhaResponseDTOToTrilha (TrilhaResponseDTO trilhaResponseDTO);

    TrilhaResponseDTO trilhaToTrilhaResponseDTO (Trilha trilha);

    List<TrilhaResponseDTO> trilhasToTrilhaReponseDTO(List<Trilha> trilhas);

}
