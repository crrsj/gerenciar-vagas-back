package br.com.gerenciamento.exceptions;

import org.springframework.validation.FieldError;

public record ValidarCampos(String campos, String mensagem) {
    public ValidarCampos(FieldError erros){
        this(erros.getField(), erros.getDefaultMessage());
    }
}
