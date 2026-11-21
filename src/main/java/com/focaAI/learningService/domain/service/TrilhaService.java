package com.focaAI.learningService.domain.service;

import com.focaAI.learningService.domain.dto.TrilhaResponseDTO;
import com.focaAI.learningService.domain.entity.Trilha;
import com.focaAI.learningService.domain.repository.TrilhaRepository;
import com.focaAI.learningService.infraestructure.web.mapper.TrilhaMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TrilhaService {

    private final TrilhaRepository trilhaRepository;
    private final TrilhaMapper trilhaMapper;

    public List<TrilhaResponseDTO> findAll(){
        return trilhaMapper.trilhasToTrilhaReponseDTO(trilhaRepository.findAll());
    }
    public TrilhaResponseDTO findByTitulo(String titulo){
        return trilhaMapper.trilhaToTrilhaResponseDTO(trilhaRepository.findByTitulo(titulo));
    }

    public TrilhaResponseDTO findByAssunto(String assunto){
        return  trilhaMapper.trilhaToTrilhaResponseDTO(trilhaRepository.findByAssuntoIgnoreCase(assunto));
    }

    public void save(Trilha trilha){
        trilhaRepository.save(trilha);
    }
}
