package br.com.gerenciamento.dto;

import br.com.gerenciamento.enums.Formacao;
import jakarta.persistence.Column;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.Data;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@Data
public class CandidatoDTO {

    private Long id;
    private String dataCadastro = LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss"));
    @NotBlank(message = "não pode estar em branco")
    private String nome;
    @NotBlank(message = "não pode estar em branco")
    @Pattern(regexp = "\\(\\d{2}\\)\\s?\\d{4,5}-\\d{4}", message = "Telefone inválido. Use o formato (XX) XXXXX-XXXX")
    private String telefone;
    @Email
    private String email;
    @NotBlank(message = "não pode estar em branco")
    private String uriLinkedin;
    @NotBlank(message = "não pode estar em branco")
    private String urlGithub;
    private String urlYoutube;
    private Formacao formacao;
}
