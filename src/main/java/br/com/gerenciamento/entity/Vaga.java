package br.com.gerenciamento.entity;

import br.com.gerenciamento.enums.Contratacao;
import br.com.gerenciamento.enums.LocaldeTrabalho;
import br.com.gerenciamento.enums.Plataforma;
import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@Entity
@Table(name = "tb_vagas")
@Data
public class Vaga {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String empresa;
    private String dataInscricao = LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss"));
    private String titulo;
    @Enumerated(EnumType.STRING)
    private Plataforma plataforma;
    private String etapa;
    private String descricaoVaga;
    @Enumerated(EnumType.STRING)
    private LocaldeTrabalho localDeTrabalho;
    @Enumerated(EnumType.STRING)
    private Contratacao contratacao;
    private Double salario;
    @JoinColumn(name = "candidatoId")
    @ManyToOne
    private Candidato  candidato;
}
