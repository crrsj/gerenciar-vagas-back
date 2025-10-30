package br.com.gerenciamento.controller;

import br.com.gerenciamento.dto.CandidatoDTO;
import br.com.gerenciamento.service.CandidatoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

@RestController
@RequestMapping("/candidatos")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class CandidatoController {

    private final CandidatoService candidatoService;

    @PostMapping
    @Operation(summary = "endpoint responsável por cadastrar o candidato.")
    @ApiResponse(responseCode = "201", description = " success", content = {
            @Content(mediaType = "application.json", schema = @Schema(implementation = ResponseEntity.class))
    })
    public ResponseEntity<CandidatoDTO>salvarCandidato(@RequestBody @Valid CandidatoDTO candidatoDTO){
        var salvar = candidatoService.salvarCandidato(candidatoDTO);
        var uri = ServletUriComponentsBuilder.fromCurrentRequest().path("/{id}")
                .buildAndExpand(salvar.getId()).toUri();
        return ResponseEntity.created(uri).body(salvar);
    }


    @GetMapping
    @Operation(summary = "endpoint responsavel por buscar candidatos.")
    @ApiResponse(responseCode = "200", description = " success", content = {
            @Content(mediaType = "application.json", schema = @Schema(implementation = ResponseEntity.class))
    })
    public ResponseEntity<Page<CandidatoDTO>> listarCandidatos(Pageable pageable) {
        Page<CandidatoDTO> candidatos = candidatoService.listarCandidatos(pageable);
        return ResponseEntity.ok(candidatos);
    }

    @GetMapping("/{id}")
    @Operation(summary = "endpoint responsavel por buscar candidato pelo ID.")
    @ApiResponse(responseCode = "200", description = " success", content = {
            @Content(mediaType = "application.json", schema = @Schema(implementation = ResponseEntity.class))
    })
    public ResponseEntity<CandidatoDTO>buscarPorId(@PathVariable Long id){
        return ResponseEntity.ok(candidatoService.buscarPorId(id));
    }

    @PutMapping("/{id}")
    @Operation(summary = "endpoint responsavel por buscar e atualizar candidato pelo ID.")
    @ApiResponse(responseCode = "200", description = " success", content = {
            @Content(mediaType = "application.json", schema = @Schema(implementation = ResponseEntity.class))
    })
    public ResponseEntity<CandidatoDTO>atualizarCandidatos(@PathVariable Long id,@RequestBody CandidatoDTO candidatoDTO){
        return ResponseEntity.ok(candidatoService.atualizarCandidato(id,candidatoDTO));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "endpoint responsavel por excluir candidato.")
    @ApiResponse(responseCode = "204", description = " success", content = {
            @Content(mediaType = "application.json", schema = @Schema(implementation = ResponseEntity.class))
    })
    public ResponseEntity<Void>excluirCandidato(@PathVariable Long id){
        candidatoService.excluirCandidatos(id);
        return ResponseEntity.noContent().build();
    }

}
