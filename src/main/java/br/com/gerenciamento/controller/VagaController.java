package br.com.gerenciamento.controller;

import br.com.gerenciamento.dto.VagaDTO;
import br.com.gerenciamento.service.VagaService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import lombok.RequiredArgsConstructor;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

@RestController
@RequestMapping("/vagas")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class VagaController {

    private final VagaService vagaService;


    @PostMapping("/{candidatoId}")
    @Operation(summary = "endpoint responsavel por cadastrar vaga passando o ID do candidato.")
    @ApiResponse(responseCode = "201", description = " success", content = {
            @Content(mediaType = "application.json", schema = @Schema(implementation = ResponseEntity.class))
    })
    public ResponseEntity<VagaDTO>salvarVaga(@PathVariable Long candidatoId, @RequestBody VagaDTO vagaDTO){
        var salvar = vagaService.salvarVaga(candidatoId,vagaDTO);
        var uri = ServletUriComponentsBuilder.fromCurrentRequest().path("/{id}")
                .buildAndExpand(salvar.getId()).toUri();
        return ResponseEntity.created(uri).body(salvar);
    }

    @GetMapping
    @Operation(summary = "endpoint responsavel por buscar vagas.")
    @ApiResponse(responseCode = "200", description = " success", content = {
            @Content(mediaType = "application.json", schema = @Schema(implementation = ResponseEntity.class))
    })
    public ResponseEntity<Page<VagaDTO>>listarVagas(Pageable pageable){
        Page<VagaDTO>listar = vagaService.listarVagas(pageable);
        return ResponseEntity.ok(listar);
    }

    @GetMapping("/{id}")
    @Operation(summary = "endpoint responsavel por buscar vaga pelo ID.")
    @ApiResponse(responseCode = "200", description = " success", content = {
            @Content(mediaType = "application.json", schema = @Schema(implementation = ResponseEntity.class))
    })
    public ResponseEntity<VagaDTO>buscarPorId(@PathVariable Long id){
        return ResponseEntity.ok(vagaService.buscarPorId(id));
    }

    @PutMapping("/{id}")
    @Operation(summary = "endpoint responsavel por buscar e atualizar vaga pelo ID.")
    @ApiResponse(responseCode = "200", description = " success", content = {
            @Content(mediaType = "application.json", schema = @Schema(implementation = ResponseEntity.class))
    })
    public ResponseEntity<VagaDTO>atualizarVaga(@PathVariable Long id,@RequestBody VagaDTO vagaDTO ){
        return ResponseEntity.ok(vagaService.atualizarVaga(id, vagaDTO));

    }

    @DeleteMapping("/{id}")
    @Operation(summary = "endpoint responsavel por excluir vaga.")
    @ApiResponse(responseCode = "204", description = " success", content = {
            @Content(mediaType = "application.json", schema = @Schema(implementation = ResponseEntity.class))
    })
    public ResponseEntity<Void>excluirVaga(@PathVariable Long id){
       vagaService.excluirVaga(id);
       return ResponseEntity.noContent().build();

   }
}
