package br.com.gerenciamento.dto;

import br.com.gerenciamento.entity.Candidato;
import br.com.gerenciamento.enums.Contratacao;
import br.com.gerenciamento.enums.LocaldeTrabalho;
import br.com.gerenciamento.enums.Plataforma;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@Data
public class VagaDTO {

    private Long id;
    @NotBlank(message = "não pode estar em branco")
    private String empresa;
    @NotBlank(message = "não pode estar em branco")
    private String titulo;
    private String dataInscricao = LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss"));
    private Plataforma plataforma;
    private String etapa;
    private String descricaoVaga;
    private LocaldeTrabalho localDeTrabalho;
    private Contratacao contratacao;
    private Double salario;

    private Candidato candidato;
}
