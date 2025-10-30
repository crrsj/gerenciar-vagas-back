package br.com.gerenciamento.exceptions;

import org.springframework.http.HttpStatus;

public record MensagemDeErro(HttpStatus status,String mensagem){
}
