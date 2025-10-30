package br.com.gerenciamento.exceptions;

public class CandidatoNaoEncontrado extends RuntimeException {

    public CandidatoNaoEncontrado(String mensagem){
        super(mensagem);
    }

    public CandidatoNaoEncontrado() {
        super();
    }
}
