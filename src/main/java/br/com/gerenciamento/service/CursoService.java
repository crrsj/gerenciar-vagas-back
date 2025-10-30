package br.com.gerenciamento.service;

import br.com.gerenciamento.dto.CursoDTO;
import br.com.gerenciamento.entity.Curso;
import br.com.gerenciamento.exceptions.CandidatoNaoEncontrado;
import br.com.gerenciamento.exceptions.CursoNaoEncontrado;
import br.com.gerenciamento.repository.CandidatoRepository;
import br.com.gerenciamento.repository.CursoRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CursoService {

    private final ModelMapper modelMapper;
    private final CandidatoRepository candidatoRepository;
    private final CursoRepository cursoRepository;

    @Transactional
    public CursoDTO salvarCurso(Long candidatoId, CursoDTO cursoDTO){
        var candidato = candidatoRepository.findById(candidatoId).orElseThrow(CandidatoNaoEncontrado::new);
        var curso = modelMapper.map(cursoDTO, Curso.class);
        curso.setCandidato(candidato);
        if (curso.getAnoInicio() > curso.getAnoFim()) {
            throw new IllegalArgumentException();
        }

        var cursoSalvo = cursoRepository.save(curso);
        return modelMapper.map(cursoSalvo, CursoDTO.class);
    }

    public Page<CursoDTO>listarCursos(Pageable pageable){
        return cursoRepository.findAll(pageable).map(curso-> modelMapper.map(curso, CursoDTO.class));
    }

    public CursoDTO buscarPorId(Long id){
        var buscar = cursoRepository.findById(id).orElseThrow(CursoNaoEncontrado::new);
        return modelMapper.map(buscar, CursoDTO.class);
    }

    public CursoDTO atualizarCurso(Long id,CursoDTO cursoDTO){
        var atualizar = cursoRepository.findById(id).orElseThrow(CursoNaoEncontrado::new);
        modelMapper.map(cursoDTO,atualizar);
        return modelMapper.map(atualizar, CursoDTO.class);
    }

    @Transactional
    public void excluirCurso(Long id){
        var curso = cursoRepository.findById(id)
                .orElseThrow(CursoNaoEncontrado::new);
        cursoRepository.delete(curso);
    }
}
