package br.com.gerenciamento.dto;

import br.com.gerenciamento.entity.Candidato;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class CursoDTO {

    private Long id;
    @NotBlank(message = "não pode estar em branco")
    private String nomeCurso;
    @NotBlank(message = "não pode estar em branco")
    private String instituicao;
    private Integer anoInicio;
    private Integer anoFim;
    private String descricao;
    private Candidato candidato;
}
