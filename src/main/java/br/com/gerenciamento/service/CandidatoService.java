package br.com.gerenciamento.service;

import br.com.gerenciamento.dto.CandidatoDTO;
import br.com.gerenciamento.entity.Candidato;
import br.com.gerenciamento.exceptions.CandidatoNaoEncontrado;
import br.com.gerenciamento.repository.CandidatoRepository;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CandidatoService {

    private final CandidatoRepository candidatoRepository;
    private final ModelMapper modelMapper;

    public CandidatoDTO salvarCandidato(CandidatoDTO candidatoDTO) {
        var salvar = modelMapper.map(candidatoDTO, Candidato.class);
        var candidatoSalvo = candidatoRepository.save(salvar);
        return modelMapper.map(candidatoSalvo, CandidatoDTO.class);

    }

    public Page<CandidatoDTO> listarCandidatos(Pageable pageable) {
        return candidatoRepository.findAll(pageable).map(candidato -> modelMapper.map(candidato, CandidatoDTO.class));
    }

    public CandidatoDTO buscarPorId(Long id) {
        var buscar = candidatoRepository.findById(id).orElseThrow(CandidatoNaoEncontrado::new);
        return modelMapper.map(buscar, CandidatoDTO.class);
    }

    public CandidatoDTO atualizarCandidato(Long id, CandidatoDTO candidatoDTO) {
        var atualizar = candidatoRepository.findById(id).orElseThrow(CandidatoNaoEncontrado::new);
        modelMapper.map(candidatoDTO, atualizar);
        var candidatoAtualizado = candidatoRepository.save(atualizar);
        return modelMapper.map(candidatoAtualizado, CandidatoDTO.class);
    }

    public void excluirCandidatos(Long id) {
        var candidato = candidatoRepository.findById(id).orElseThrow(CandidatoNaoEncontrado::new);
        candidatoRepository.delete(candidato);
    }
}