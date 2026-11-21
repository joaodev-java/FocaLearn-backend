package com.focaAI.learningService.domain.entity;

import com.focaAI.learningService.domain.dto.ModuloDTO;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Entity
@Table(name = "trilhas")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class Trilha {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "assunto", nullable = false)
    private String assunto;
    @Column(name = "titulo", nullable = false)
    private String titulo;
    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "modulos", columnDefinition = "jsonb")
    private List<ModuloDTO> modulos = new ArrayList<>();

    @OneToMany(mappedBy = "trilha", cascade = CascadeType.ALL)
    @OrderBy("id ASC")
    private List<Desafio> desafios = new ArrayList<>();



    public void addDesafio(Desafio desafio) {
        this.desafios.add(desafio);
        desafio.setTrilha(this);
    }



}
