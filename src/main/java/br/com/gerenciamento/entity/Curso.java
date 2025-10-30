package br.com.gerenciamento.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
@Entity
@Table(name="tb_cursos")
public class Curso {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nomeCurso;
    private String instituicao;
    private Integer anoInicio;
    private Integer anoFim;
    @Size(max = 500)
    private String descricao;
    @JoinColumn(name = "candidatoId")
    @ManyToOne
    private Candidato candidato;
}
