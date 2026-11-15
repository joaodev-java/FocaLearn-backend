package com.focaAI.learningService.domain.controller;

import com.focaAI.learningService.domain.dto.TrilhaResponseDTO;
import com.focaAI.learningService.domain.service.TrilhaService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping(path = "/trilha")
@RequiredArgsConstructor
public class TrilhaController {

    private final TrilhaService trilhaService;

    @GetMapping
    public ResponseEntity<List<TrilhaResponseDTO>> findAll(){
        return new ResponseEntity<>(trilhaService.findAll(), HttpStatus.OK);
    }

    @GetMapping(path = "/titulo/{titulo}")
    public ResponseEntity<TrilhaResponseDTO> findByTitulo(@PathVariable String titulo){
        return  new ResponseEntity<>(trilhaService.findByTitulo(titulo), HttpStatus.OK);
    }
    @GetMapping(path = "/assunto/{assunto}")
    public ResponseEntity<TrilhaResponseDTO> findByAssunto(@PathVariable String assunto){
        return  new ResponseEntity<>(trilhaService.findByAssunto(assunto), HttpStatus.OK);
    }

}
