package br.com.gerenciamento.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class TratamentoDeErros {

    @ExceptionHandler(CandidatoNaoEncontrado.class)
    public ResponseEntity<MensagemDeErro>candidatoNaoEncontrado(){
      var msg = new MensagemDeErro(HttpStatus.BAD_REQUEST,"Candidato não encontrado não encontrado");
      return ResponseEntity.badRequest().body(msg);
    }

    @ExceptionHandler(CursoNaoEncontrado.class)
    public ResponseEntity<MensagemDeErro>cursoNaoEncontrado(){
        var msg = new MensagemDeErro(HttpStatus.BAD_REQUEST,"Curso não encontrado");
        return ResponseEntity.badRequest().body(msg);
    }

    @ExceptionHandler(VagaNaoEncontrada.class)
    public ResponseEntity<MensagemDeErro>vagaNaoEncontrada(){
      var msg = new MensagemDeErro(HttpStatus.BAD_REQUEST,"Vaga não encontrada");
      return ResponseEntity.badRequest().body(msg);
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<MensagemDeErro>excessaoDeArgumentoIlegal(){
        var msg = new MensagemDeErro(HttpStatus.BAD_REQUEST,"Erro ao salvar curso,data de inicio maior que data do fim");
        return ResponseEntity.badRequest().body(msg);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<?>validarCampos(MethodArgumentNotValidException ex){
        var erros = ex.getFieldErrors();
        return ResponseEntity.badRequest().body(erros.stream().map(ValidarCampos::new).toList());
    }



}
