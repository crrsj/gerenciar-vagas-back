package br.com.gerenciamento.controller;

import br.com.gerenciamento.dto.CandidatoDTO;
import br.com.gerenciamento.dto.CursoDTO;
import br.com.gerenciamento.service.CursoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import jakarta.validation.constraints.Pattern;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

@RestController
@RequestMapping("/cursos")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class CursoController {

    private final CursoService cursoService;

    @PostMapping("/{candidatoId}")
    @Operation(summary = "endpoint responsavel por cadastrar cursos passando o ID do candidato.")
    @ApiResponse(responseCode = "201", description = " success", content = {
            @Content(mediaType = "application.json", schema = @Schema(implementation = ResponseEntity.class))
    })
    public ResponseEntity<CursoDTO>salvarCurso(@PathVariable Long candidatoId, @RequestBody CursoDTO cursoDTO){
        var salvar = cursoService.salvarCurso(candidatoId, cursoDTO);
        var uri = ServletUriComponentsBuilder.fromCurrentRequest().path("/{id}")
                .buildAndExpand(salvar.getId()).toUri();
        return ResponseEntity.created(uri).body(salvar);
    }

    @GetMapping
    @Operation(summary = "endpoint responsavel por buscar cursos.")
    @ApiResponse(responseCode = "200", description = " success", content = {
            @Content(mediaType = "application.json", schema = @Schema(implementation = ResponseEntity.class))
    })
    public ResponseEntity<Page<CursoDTO>>listarCursos(Pageable pageable){
        Page<CursoDTO> cursos = cursoService.listarCursos(pageable);
        return ResponseEntity.ok(cursos);
    }

    @GetMapping("/{id}")
    @Operation(summary = "endpoint responsavel por buscar curso pelo ID.")
    @ApiResponse(responseCode = "200", description = " success", content = {
            @Content(mediaType = "application.json", schema = @Schema(implementation = ResponseEntity.class))
    })
    public ResponseEntity<CursoDTO>buscarPorId(@PathVariable Long id){
        return ResponseEntity.ok(cursoService.buscarPorId(id));
    }

    @PutMapping("/{id}")
    @Operation(summary = "endpoint responsavel por buscar e atualizar curso pelo ID.")
    @ApiResponse(responseCode = "200", description = " success", content = {
            @Content(mediaType = "application.json", schema = @Schema(implementation = ResponseEntity.class))
    })
    public ResponseEntity<CursoDTO>atualizarCurso(@PathVariable Long id, @RequestBody CursoDTO cursoDTO){
        return ResponseEntity.ok(cursoService.atualizarCurso(id, cursoDTO));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "endpoint responsavel por excluir cursos.")
    @ApiResponse(responseCode = "204", description = " success", content = {
            @Content(mediaType = "application.json", schema = @Schema(implementation = ResponseEntity.class))
    })
    public ResponseEntity<Void>excluirCurso(@PathVariable Long id){
        cursoService.excluirCurso(id);
        return ResponseEntity.noContent().build();
    }
}
