package br.com.gerenciamento.exceptions;

public class VagaNaoEncontrada extends RuntimeException {

    public VagaNaoEncontrada(String mensagem){
        super(mensagem);
    }

    public VagaNaoEncontrada(){
        super();
    }
}
