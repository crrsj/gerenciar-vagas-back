package br.com.gerenciamento.exceptions;

public class CursoNaoEncontrado extends RuntimeException {
    public CursoNaoEncontrado(String mensagem){
        super(mensagem);
    }

    public CursoNaoEncontrado(){
        super();
    }
}
