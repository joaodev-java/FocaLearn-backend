package com.focaAI.learningService.domain.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.focaAI.learningService.domain.dto.PistaDTO;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.util.List;

@Entity
@Table(name = "desafios")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class Desafio {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, cascade = CascadeType.ALL)
    @JoinColumn(name = "trilha_id")
    @JsonIgnore
    private Trilha trilha;

    @Column(name = "tipo", columnDefinition = "TEXT")
    private String tipo;
    @Column(name = "titulo", columnDefinition = "TEXT")
    private String titulo;
    @Column(name = "dificuldade", columnDefinition = "TEXT")
    private String dificuldade;
    @Column(name = "pergunta", columnDefinition = "TEXT")
    private String pergunta;
    @Column(name = "codigo", columnDefinition = "TEXT")
    private String codigo;
    @Column(name = "correta", columnDefinition = "TEXT")
    private Integer correta;
    @Column(name = "dica", columnDefinition = "TEXT")
    private String dica;
    @Column(name = "explicacao", columnDefinition = "TEXT")
    private String explicacao;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(columnDefinition = "jsonb")
    private List<String> opcoes;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(columnDefinition = "jsonb")
    private List<String> linhas;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(columnDefinition = "jsonb")
    private List<PistaDTO> pistas;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(columnDefinition = "jsonb")
    private List<String> causas;




}