package br.com.gerenciamento.entity;


import br.com.gerenciamento.enums.Formacao;
import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@Data
@Entity
@Table(name="tb_candidato")
public class Candidato {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String dataCadastro = LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss"));
    private String nome;
    private String telefone;
    private String email;
    private String uriLinkedin;
    private String urlGithub;
    private String urlYoutube;
    @Enumerated(EnumType.STRING)
    private Formacao formacao;


}
